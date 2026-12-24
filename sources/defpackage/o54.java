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
public class o54 extends i01 implements f38 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final io F1;
    public final a54 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final na2 m1;
    public final b54 n1;
    public final g54 o1;
    public final hy p1;
    public f54 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final q19 v1;
    public final ai5 w1;
    public final r97 x1;
    public final tm2 y1;
    public o8 z1;

    public o54(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.h8c r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o54.<init>(org.telegram.ui.ActionBar.e, android.content.Context, h8c, java.util.ArrayList):void");
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final st2 st2Var, final j24 j24Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = hwc.w0;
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
                Runnable runnable = (Runnable) x57.e0(i).X.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (st2Var != null) {
                        st2Var.a(Boolean.TRUE);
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
                        final st2 st2Var2 = st2Var;
                        final j24 j24Var2 = j24Var;
                        cn.g3(new Runnable() {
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
                                st2 st2Var3 = st2Var2;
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
                                            w51.g(eVar3, new cnb(context, tLObject3, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            x57.e0(i4).E1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                                        }
                                        if (st2Var3 != null) {
                                            st2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), xo6.M0(2131751028, null), 0).show();
                                        if (st2Var3 != null) {
                                            st2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (st2Var3 != null) {
                                        st2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    tk4.g(e, true);
                                }
                                x57.e0(i4).e1(i3, false, true, false, new lq3(j24Var2, (byte) 6));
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
        e eVar = this.l1;
        if (eVar != null) {
            new z19(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).u0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void E0() {
        ArrayList arrayList;
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        if (this.s1 == null) {
            return;
        }
        b54 b54Var = this.n1;
        if (b54Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(b54Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        x57 e0 = x57.e0(this.a);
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
        if (b54Var.a != null && arrayList.size() == b54Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new cv1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(m93.h);
            this.K1.start();
        }
        this.L1 = z;
        hy hyVar = this.p1;
        if (!z) {
            hyVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                r97 r97Var = this.x1;
                r97Var.b = i;
                r97Var.d(E, (cn.q.y / 2) - cn.M(170.0f), false, false);
            } else {
                hyVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            f54 f54Var = this.q1;
            int i5 = this.H1;
            o54 o54Var = f54Var.c;
            boolean z2 = o54Var.B1;
            b54 b54Var2 = o54Var.n1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = b54Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (b54Var2.c.length > 1) {
                    size = Math.min(o54Var.w1.J << 1, size);
                }
                if (i6 == i5) {
                    i4 = i4 + size + 1;
                    break;
                } else {
                    i4 += size + 2;
                    i6++;
                }
            }
            this.E1 = i4;
            this.F1.f(true, 1.0f);
            hyVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        q19 q19Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (z3 && !this.A1) {
            q19Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(xo6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(xo6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final o54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        st2 st2Var;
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
                                    o54 o54Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = o54Var2.l1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            st2Var = new st2(o54Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            st2Var = null;
                                        }
                                        o54.A0(eVar, tLObject, z4, st2Var, null);
                                        i10++;
                                    } else {
                                        o54Var2.B0(true);
                                        if (size2 <= 1) {
                                            o54Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                o54 o54Var3 = this.b;
                                o54Var3.dismiss();
                                e eVar2 = o54Var3.l1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    x57 e02 = x57.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.K;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y50.g(1, arrayList6)) != null) {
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
                                                        e02.M.l(tL_messages_stickerSet3.set.id);
                                                        e02.N.l(tL_messages_stickerSet3.set.id);
                                                        e02.R.remove(tL_messages_stickerSet3.set.short_name);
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
                                        int i15 = e02.c0[i7];
                                        long[] jArr = e02.b0;
                                        long t = x57.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        j38 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                        }
                                        cnb cnbVar = new cnb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        u51 u51Var = new u51(null, context, z8);
                                        u51Var.b = new pq6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        u51Var.c = new vy2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        cnbVar.setButton(u51Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new u46(u51Var, (byte) 29));
                                        }
                                        w51.g(eVar2, cnbVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                        Context context2 = o54Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            x57.e0(hwc.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                o54Var3.B0(false);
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
                    textView2.setText(xo6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(xo6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final o54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        st2 st2Var;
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
                                    o54 o54Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = o54Var2.l1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            st2Var = new st2(o54Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            st2Var = null;
                                        }
                                        o54.A0(eVar, tLObject, z4, st2Var, null);
                                        i10++;
                                    } else {
                                        o54Var2.B0(true);
                                        if (size2 <= 1) {
                                            o54Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                o54 o54Var3 = this.b;
                                o54Var3.dismiss();
                                e eVar2 = o54Var3.l1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    x57 e02 = x57.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.K;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y50.g(1, arrayList6)) != null) {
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
                                                        e02.M.l(tL_messages_stickerSet3.set.id);
                                                        e02.N.l(tL_messages_stickerSet3.set.id);
                                                        e02.R.remove(tL_messages_stickerSet3.set.short_name);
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
                                        int i15 = e02.c0[i7];
                                        long[] jArr = e02.b0;
                                        long t = x57.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        j38 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                        }
                                        cnb cnbVar = new cnb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        u51 u51Var = new u51(null, context, z8);
                                        u51Var.b = new pq6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        u51Var.c = new vy2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        cnbVar.setButton(u51Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new u46(u51Var, (byte) 29));
                                        }
                                        w51.g(eVar2, cnbVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                        Context context2 = o54Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            x57.e0(hwc.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                o54Var3.B0(false);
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
        q19Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        G0(false);
    }

    public final void F0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (cn.B(l8c.u0(l8c.b5, this.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (cn.B(l8c.s(l8c.u0(l8c.m8, this.K0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        cn.p3(this, z2);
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
        if (!this.I1 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.u1.getVisibility() == 0) {
            i = cn.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.A1;
        hy hyVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = cn.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(cn.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(m93Var).start();
            ViewPropertyAnimator animate3 = hyVar.animate();
            if (!z3 && !z) {
                f7 = cn.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(m93Var).start();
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
                M = cn.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(cn.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = cn.M(68.0f) - f5;
            }
            hyVar.setTranslationY(f7);
        }
        this.I1 = z;
    }

    @Override
    public final int L() {
        int measuredHeight;
        int i = 0;
        hy hyVar = this.p1;
        if (hyVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = hyVar.getMeasuredHeight();
        }
        int z0 = measuredHeight - z0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return cn.M(8.0f) + z0 + i + cn.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k54 k54Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == j38.z0) {
            int i3 = 0;
            while (true) {
                hy hyVar = this.p1;
                if (i3 < hyVar.getChildCount()) {
                    View childAt = hyVar.getChildAt(i3);
                    if ((childAt instanceof k54) && (tL_messages_stickerSet = (k54Var = (k54) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        k54Var.a(x57.e0(this.a).E0(k54Var.r.set.id, true), true);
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
        g54 g54Var = this.o1;
        if (g54Var != null && g54Var.s) {
            g54Var.s = false;
            g54Var.invalidate();
        }
        super.dismiss();
        b54 b54Var = this.n1;
        if (b54Var != null) {
            j38.f(b54Var.d).n(b54Var, j38.D0);
        }
        j38.e().k(j38.m1, 4);
    }

    @Override
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            tm2 tm2Var = this.y1;
            if (tm2Var != null) {
                tm2Var.b(l8c.u0(l8c.xi, this.K0));
            }
            g54 g54Var = this.o1;
            if (g54Var != null && (bool = g54Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.a).b(this, j38.z0);
    }

    @Override
    public final void onBackPressed() {
        if (p13.e().E) {
            p13.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.a).n(this, j38.z0);
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        lu1 lu1Var;
        super.show();
        f54 f54Var = new f54(this);
        this.q1 = f54Var;
        this.p1.setAdapter(f54Var);
        j38.e().k(j38.l1, 4);
        b54 b54Var = this.n1;
        if (!b54Var.e) {
            b54Var.e = true;
            o54 o54Var = b54Var.f;
            int i = b54Var.d;
            b54Var.b = new ArrayList(b54Var.a.size());
            b54Var.c = new ArrayList[b54Var.a.size()];
            j38.f(i).b(b54Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < b54Var.c.length) {
                    TLRPC.TL_messages_stickerSet n0 = x57.e0(i).n0((TLRPC.InputStickerSet) b54Var.a.get(i2), null, false, false, new ww1(b54Var, zArr, (byte) 19));
                    if (b54Var.c.length == 1 && n0 != null && (stickerSet = n0.set) != null && !stickerSet.emojis) {
                        cn.g3(new l54(b54Var, (byte) 0));
                        Context context = o54Var.getContext();
                        e eVar = o54Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) b54Var.a.get(i2);
                        e eVar2 = o54Var.l1;
                        if (eVar2 instanceof yx1) {
                            lu1Var = ((yx1) eVar2).e0;
                        } else {
                            lu1Var = null;
                        }
                        new iob(context, eVar, inputStickerSet, null, lu1Var, o54Var.K0).show();
                    } else {
                        b54Var.b.add(n0);
                        b54Var.a(i2, n0);
                        i2++;
                    }
                } else {
                    o54 o54Var2 = b54Var.h;
                    o54Var2.E0();
                    hy hyVar = o54Var2.p1;
                    if (hyVar != null && hyVar.getAdapter() != null) {
                        hyVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.l1;
        if (eVar3 == null) {
            currentAccount = hwc.w0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        x57.e0(currentAccount).E(5);
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        hy hyVar = this.p1;
        if (hyVar != null && hyVar.getChildCount() >= 1) {
            View childAt = hyVar.getChildAt(0);
            na2 na2Var = this.m1;
            if (childAt != na2Var) {
                return this.b.getPaddingTop();
            }
            return na2Var.getBottom() + ((int) hyVar.getY());
        }
        return this.b.getPaddingTop();
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
