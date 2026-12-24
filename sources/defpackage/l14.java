package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuffColorFilter;
import android.util.LongSparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_installStickerSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public class l14 extends ry0 implements tw7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final gn C1;
    public final x04 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final i82 j1;
    public final y04 k1;
    public final d14 l1;
    public final ex m1;
    public c14 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final cv8 s1;
    public final jc5 t1;
    public final q37 u1;
    public final nk2 v1;
    public o8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    public l14(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.k0c r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l14.<init>(org.telegram.ui.ActionBar.e, android.content.Context, k0c, java.util.ArrayList):void");
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final ir2 ir2Var, final nz3 nz3Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = znc.t0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
            } else {
                tL_messages_stickerSet = null;
            }
            if (tL_messages_stickerSet != null) {
                stickerSet = tL_messages_stickerSet.set;
            } else if (tLObject instanceof TLRPC.StickerSet) {
                stickerSet = (TLRPC.StickerSet) tLObject;
            }
            final TLRPC.StickerSet stickerSet2 = stickerSet;
            if (stickerSet2 != null) {
                Runnable runnable = (Runnable) uz6.e0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (ir2Var != null) {
                        ir2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tLMethod_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_installStickerSet, new RequestDelegate() {
                    @Override
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final ir2 ir2Var2 = ir2Var;
                        final nz3 nz3Var2 = nz3Var;
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                int i3;
                                TLObject tLObject3;
                                TLObject tLObject4 = tLObject2;
                                TLRPC.StickerSet stickerSet4 = TLRPC.StickerSet.this;
                                if (stickerSet4.masks) {
                                    i3 = 1;
                                } else if (stickerSet4.emojis) {
                                    i3 = 5;
                                } else {
                                    i3 = 0;
                                }
                                TLRPC.TL_error tL_error2 = tL_error;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                ir2 ir2Var3 = ir2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject5 = tL_messages_stickerSet2;
                                            if (tLObject5 == null) {
                                                tLObject3 = stickerSet4;
                                            } else {
                                                tLObject3 = tLObject5;
                                            }
                                            b41.g(eVar3, new hfb(context, tLObject3, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            uz6.e0(i4).E1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                                        }
                                        if (ir2Var3 != null) {
                                            ir2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), wi6.M0(2131751061, null), 0).show();
                                        if (ir2Var3 != null) {
                                            ir2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (ir2Var3 != null) {
                                        ir2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    zf4.g(e, true);
                                }
                                uz6.e0(i4).e1(i3, false, true, false, new zh3(nz3Var2, (byte) 7));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void D0() {
        e eVar = this.i1;
        if (eVar != null) {
            new lv8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).u0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void E0() {
        ArrayList arrayList;
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        if (this.p1 == null) {
            return;
        }
        y04 y04Var = this.k1;
        if (y04Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(y04Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        uz6 e0 = uz6.e0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                if (!e0.E0(stickerSet.id, true)) {
                    arrayList3.add(tL_messages_stickerSet);
                } else {
                    arrayList2.add(tL_messages_stickerSet);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        if (y04Var.a != null && arrayList.size() == y04Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new a02(this, (byte) 21));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(a73.h);
            this.H1.start();
        }
        this.I1 = z;
        ex exVar = this.m1;
        if (!z) {
            exVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                q37 q37Var = this.u1;
                q37Var.b = i;
                q37Var.d(E, (bm.q.y / 2) - bm.M(170.0f), false, false);
            } else {
                exVar.E0(E);
            }
            this.A1 = this.n1.E(this.E1);
            c14 c14Var = this.n1;
            int i5 = this.E1;
            l14 l14Var = c14Var.c;
            boolean z2 = l14Var.y1;
            y04 y04Var2 = l14Var.k1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = y04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (y04Var2.c.length > 1) {
                    size = Math.min(l14Var.t1.J << 1, size);
                }
                if (i6 == i5) {
                    i4 = i4 + size + 1;
                    break;
                } else {
                    i4 += size + 2;
                    i6++;
                }
            }
            this.B1 = i4;
            this.C1.f(true, 1.0f);
            exVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        cv8 cv8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (z3 && !this.x1) {
            cv8Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(wi6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(wi6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final l14 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        ir2 ir2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (r3) {
                            case 0:
                                ArrayList arrayList5 = arrayList4;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                int i10 = 0;
                                while (true) {
                                    int size3 = arrayList5.size();
                                    l14 l14Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = l14Var2.i1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            ir2Var = new ir2(l14Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            ir2Var = null;
                                        }
                                        l14.A0(eVar, tLObject, z4, ir2Var, null);
                                        i10++;
                                    } else {
                                        l14Var2.B0(true);
                                        if (size2 <= 1) {
                                            l14Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                l14 l14Var3 = this.b;
                                l14Var3.dismiss();
                                e eVar2 = l14Var3.i1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    uz6 e02 = uz6.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) o40.h(1, arrayList6)) != null) {
                                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                        if (stickerSet2.masks) {
                                            i7 = 1;
                                        } else if (stickerSet2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                            ((TLRPC.TL_messages_stickerSet) arrayList6.get(i11)).set.archived = false;
                                        }
                                        ?? r8 = new int[arrayList6.size()];
                                        int i12 = 0;
                                        while (i12 < arrayListArr2[i7].size()) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i7].get(i12);
                                            int i13 = i9;
                                            while (true) {
                                                if (i13 < arrayList6.size()) {
                                                    i8 = i9;
                                                    z6 = z7;
                                                    if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i13)).set.id) {
                                                        r8[i13] = i12;
                                                        arrayListArr2[i7].remove(i12);
                                                        e02.J.l(tL_messages_stickerSet3.set.id);
                                                        e02.K.l(tL_messages_stickerSet3.set.id);
                                                        e02.O.remove(tL_messages_stickerSet3.set.short_name);
                                                    } else {
                                                        i13++;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    i8 = i9;
                                                    z6 = z7;
                                                }
                                            }
                                            i12++;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        boolean z8 = i9;
                                        int i14 = z7;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i15 = e02.Z[i7];
                                        long[] jArr = e02.Y;
                                        long t = uz6.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        xw7 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                        }
                                        hfb hfbVar = new hfb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        z31 z31Var = new z31(null, context, z8);
                                        z31Var.b = new nk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        z31Var.c = new kw2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        hfbVar.setButton(z31Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new v86(z31Var, (byte) 23));
                                        }
                                        b41.g(eVar2, hfbVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                        Context context2 = l14Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            uz6.e0(znc.t0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                l14Var3.B0(false);
                                return;
                        }
                    }
                });
                G0(true);
                return;
            } else if (arrayList2.size() > 0) {
                textView.setVisibility(8);
                textView2.setVisibility(0);
                if (arrayList2.size() == 1) {
                    textView2.setText(wi6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(wi6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final l14 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        ir2 ir2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (r3) {
                            case 0:
                                ArrayList arrayList5 = arrayList2;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                int i10 = 0;
                                while (true) {
                                    int size3 = arrayList5.size();
                                    l14 l14Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = l14Var2.i1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            ir2Var = new ir2(l14Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            ir2Var = null;
                                        }
                                        l14.A0(eVar, tLObject, z4, ir2Var, null);
                                        i10++;
                                    } else {
                                        l14Var2.B0(true);
                                        if (size2 <= 1) {
                                            l14Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                l14 l14Var3 = this.b;
                                l14Var3.dismiss();
                                e eVar2 = l14Var3.i1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    uz6 e02 = uz6.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) o40.h(1, arrayList6)) != null) {
                                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                        if (stickerSet2.masks) {
                                            i7 = 1;
                                        } else if (stickerSet2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                            ((TLRPC.TL_messages_stickerSet) arrayList6.get(i11)).set.archived = false;
                                        }
                                        ?? r8 = new int[arrayList6.size()];
                                        int i12 = 0;
                                        while (i12 < arrayListArr2[i7].size()) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i7].get(i12);
                                            int i13 = i9;
                                            while (true) {
                                                if (i13 < arrayList6.size()) {
                                                    i8 = i9;
                                                    z6 = z7;
                                                    if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i13)).set.id) {
                                                        r8[i13] = i12;
                                                        arrayListArr2[i7].remove(i12);
                                                        e02.J.l(tL_messages_stickerSet3.set.id);
                                                        e02.K.l(tL_messages_stickerSet3.set.id);
                                                        e02.O.remove(tL_messages_stickerSet3.set.short_name);
                                                    } else {
                                                        i13++;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    i8 = i9;
                                                    z6 = z7;
                                                }
                                            }
                                            i12++;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        boolean z8 = i9;
                                        int i14 = z7;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i15 = e02.Z[i7];
                                        long[] jArr = e02.Y;
                                        long t = uz6.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        xw7 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                        }
                                        hfb hfbVar = new hfb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        z31 z31Var = new z31(null, context, z8);
                                        z31Var.b = new nk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        z31Var.c = new kw2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        hfbVar.setButton(z31Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new v86(z31Var, (byte) 23));
                                        }
                                        b41.g(eVar2, hfbVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                        Context context2 = l14Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            uz6.e0(znc.t0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                l14Var3.B0(false);
                                return;
                        }
                    }
                });
                G0(true);
                return;
            } else {
                textView.setVisibility(8);
                textView2.setVisibility(8);
                G0(false);
                return;
            }
        }
        cv8Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        G0(false);
    }

    public final void F0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (bm.B(p0c.u0(p0c.b5, this.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bm.B(p0c.s(p0c.u0(p0c.m8, this.H0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        bm.p3(this, z2);
    }

    public final void G0(boolean z) {
        boolean z2;
        float f;
        float M;
        float f2;
        float M2;
        float f3;
        float f4;
        int i = 0;
        if (!this.F1 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.r1.getVisibility() == 0) {
            i = bm.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.x1;
        ex exVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = bm.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(bm.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(a73Var).start();
            ViewPropertyAnimator animate3 = exVar.animate();
            if (!z3 && !z) {
                f7 = bm.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(a73Var).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            frameLayout.setAlpha(f);
            if (z) {
                M = f5;
            } else {
                M = bm.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(bm.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = bm.M(68.0f) - f5;
            }
            exVar.setTranslationY(f7);
        }
        this.F1 = z;
    }

    @Override
    public final int L() {
        int measuredHeight;
        int i = 0;
        ex exVar = this.m1;
        if (exVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = exVar.getMeasuredHeight();
        }
        int z0 = measuredHeight - z0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return bm.M(8.0f) + z0 + i + bm.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h14 h14Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == xw7.z0) {
            int i3 = 0;
            while (true) {
                ex exVar = this.m1;
                if (i3 < exVar.getChildCount()) {
                    View childAt = exVar.getChildAt(i3);
                    if ((childAt instanceof h14) && (tL_messages_stickerSet = (h14Var = (h14) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        h14Var.a(uz6.e0(this.a).E0(h14Var.r.set.id, true), true);
                    }
                    i3++;
                } else {
                    E0();
                    return;
                }
            }
        }
    }

    @Override
    public void dismiss() {
        d14 d14Var = this.l1;
        if (d14Var != null && d14Var.s) {
            d14Var.s = false;
            d14Var.invalidate();
        }
        super.dismiss();
        y04 y04Var = this.k1;
        if (y04Var != null) {
            xw7.f(y04Var.d).n(y04Var, xw7.D0);
        }
        xw7.e().k(xw7.m1, 4);
    }

    @Override
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            nk2 nk2Var = this.v1;
            if (nk2Var != null) {
                nk2Var.b(p0c.u0(p0c.xi, this.H0));
            }
            d14 d14Var = this.l1;
            if (d14Var != null && (bool = d14Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        xw7.f(this.a).b(this, xw7.z0);
    }

    @Override
    public final void onBackPressed() {
        if (fz2.e().E) {
            fz2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.a).n(this, xw7.z0);
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        ps1 ps1Var;
        super.show();
        c14 c14Var = new c14(this);
        this.n1 = c14Var;
        this.m1.setAdapter(c14Var);
        xw7.e().k(xw7.l1, 4);
        y04 y04Var = this.k1;
        if (!y04Var.e) {
            y04Var.e = true;
            l14 l14Var = y04Var.f;
            int i = y04Var.d;
            y04Var.b = new ArrayList(y04Var.a.size());
            y04Var.c = new ArrayList[y04Var.a.size()];
            xw7.f(i).b(y04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < y04Var.c.length) {
                    TLRPC.TL_messages_stickerSet n0 = uz6.e0(i).n0((TLRPC.InputStickerSet) y04Var.a.get(i2), null, false, false, new nx1(y04Var, zArr, (byte) 18));
                    if (y04Var.c.length == 1 && n0 != null && (stickerSet = n0.set) != null && !stickerSet.emojis) {
                        bm.g3(new i14(y04Var, (byte) 0));
                        Context context = l14Var.getContext();
                        e eVar = l14Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) y04Var.a.get(i2);
                        e eVar2 = l14Var.i1;
                        if (eVar2 instanceof zv1) {
                            ps1Var = ((zv1) eVar2).b0;
                        } else {
                            ps1Var = null;
                        }
                        new ngb(context, eVar, inputStickerSet, null, ps1Var, l14Var.H0).show();
                    } else {
                        y04Var.b.add(n0);
                        y04Var.a(i2, n0);
                        i2++;
                    }
                } else {
                    l14 l14Var2 = y04Var.h;
                    l14Var2.E0();
                    ex exVar = l14Var2.m1;
                    if (exVar != null && exVar.getAdapter() != null) {
                        exVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.i1;
        if (eVar3 == null) {
            currentAccount = znc.t0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        uz6.e0(currentAccount).E(5);
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        ex exVar = this.m1;
        if (exVar != null && exVar.getChildCount() >= 1) {
            View childAt = exVar.getChildAt(0);
            i82 i82Var = this.j1;
            if (childAt != i82Var) {
                return this.b.getPaddingTop();
            }
            return i82Var.getBottom() + ((int) exVar.getY());
        }
        return this.b.getPaddingTop();
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
