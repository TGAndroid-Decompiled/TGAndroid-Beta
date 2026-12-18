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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public class h44 extends jz0 implements r18 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final hn F1;
    public final t34 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final q92 m1;
    public final u34 n1;
    public final z34 o1;
    public final gx p1;
    public y34 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final d09 v1;
    public final tg5 w1;
    public final f87 x1;
    public final ql2 y1;
    public o8 z1;

    public h44(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.f6c r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h44.<init>(org.telegram.ui.ActionBar.e, android.content.Context, f6c, java.util.ArrayList):void");
    }

    public static void y0(final e eVar, TLObject tLObject, final boolean z, final ps2 ps2Var, final b24 b24Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = ztc.w0;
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
                Runnable runnable = (Runnable) l47.d0(i).X.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (ps2Var != null) {
                        ps2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                tL_messages_installStickerSet.stickerset = tL_inputStickerSetID;
                tL_inputStickerSetID.id = stickerSet2.id;
                tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tL_messages_installStickerSet, new RequestDelegate() {
                    @Override
                    public final void run(final TLObject tLObject2, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final ps2 ps2Var2 = ps2Var;
                        final b24 b24Var2 = b24Var;
                        cm.f3(new Runnable() {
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
                                ps2 ps2Var3 = ps2Var2;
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
                                            w41.g(eVar3, new elb(context, tLObject3, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            l47.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                                        }
                                        if (ps2Var3 != null) {
                                            ps2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), on6.M0(2131751064, null), 0).show();
                                        if (ps2Var3 != null) {
                                            ps2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (ps2Var3 != null) {
                                        ps2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                }
                                l47.d0(i4).d1(i3, false, true, false, new gp3(b24Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    public final void C0() {
        e eVar = this.l1;
        if (eVar != null) {
            new m09(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        ArrayList arrayList;
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        if (this.s1 == null) {
            return;
        }
        u34 u34Var = this.n1;
        if (u34Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(u34Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        l47 d0 = l47.d0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
            if (tL_messages_stickerSet != null && (stickerSet = tL_messages_stickerSet.set) != null) {
                if (!d0.D0(stickerSet.id, true)) {
                    arrayList3.add(tL_messages_stickerSet);
                } else {
                    arrayList2.add(tL_messages_stickerSet);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        if (u34Var.a != null && arrayList.size() == u34Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new h12(this, (byte) 22));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(i83.h);
            this.K1.start();
        }
        this.L1 = z;
        gx gxVar = this.p1;
        if (!z) {
            gxVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                f87 f87Var = this.x1;
                f87Var.b = i;
                f87Var.d(E, (cm.q.y / 2) - cm.M(170.0f), false, false);
            } else {
                gxVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            y34 y34Var = this.q1;
            int i5 = this.H1;
            h44 h44Var = y34Var.c;
            boolean z2 = h44Var.B1;
            u34 u34Var2 = h44Var.n1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = u34Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (u34Var2.c.length > 1) {
                    size = Math.min(h44Var.w1.J << 1, size);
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
            this.F1.e(true, 1.0f);
            gxVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        d09 d09Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (z3 && !this.A1) {
            d09Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(on6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(on6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final h44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        ps2 ps2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        h44 h44Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList4;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = h44Var2.l1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        ps2Var = new ps2(h44Var2, iArr, size2, arrayList5);
                                    } else {
                                        ps2Var = null;
                                    }
                                    h44.y0(eVar, tLObject, z4, ps2Var, null);
                                    i9++;
                                }
                                h44Var2.A0(true);
                                if (size2 <= 1) {
                                    h44Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                h44Var2.dismiss();
                                e eVar2 = h44Var2.l1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    l47 d02 = l47.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.K;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y40.g(1, arrayList6)) != null) {
                                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                        if (stickerSet2.masks) {
                                            i7 = 1;
                                        } else if (stickerSet2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                            ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                        }
                                        ?? r7 = new int[arrayList6.size()];
                                        int i11 = 0;
                                        while (i11 < arrayListArr2[i7].size()) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i7].get(i11);
                                            int i12 = i9;
                                            while (true) {
                                                if (i12 < arrayList6.size()) {
                                                    i8 = i9;
                                                    z6 = z7;
                                                    if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                        r7[i12] = i11;
                                                        arrayListArr2[i7].remove(i11);
                                                        d02.M.l(tL_messages_stickerSet3.set.id);
                                                        d02.N.l(tL_messages_stickerSet3.set.id);
                                                        d02.R.remove(tL_messages_stickerSet3.set.short_name);
                                                    } else {
                                                        i12++;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    i8 = i9;
                                                    z6 = z7;
                                                }
                                            }
                                            i11++;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        boolean z8 = i9;
                                        int i13 = z7;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i14 = d02.c0[i7];
                                        long[] jArr = d02.b0;
                                        int i15 = i7;
                                        long s = l47.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        v18 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        elb elbVar = new elb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        u41 u41Var = new u41(null, context, z8);
                                        u41Var.b = new gp6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        u41Var.c = new sx2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        elbVar.setButton(u41Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new nd6(u41Var, (byte) 23));
                                        }
                                        w41.g(eVar2, elbVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = h44Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            l47.d0(ztc.w0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                h44Var2.A0(false);
                                return;
                        }
                    }
                });
                F0(true);
                return;
            } else if (arrayList2.size() > 0) {
                textView.setVisibility(8);
                textView2.setVisibility(0);
                if (arrayList2.size() == 1) {
                    textView2.setText(on6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(on6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final h44 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        ps2 ps2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        h44 h44Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList2;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = h44Var2.l1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        ps2Var = new ps2(h44Var2, iArr, size2, arrayList5);
                                    } else {
                                        ps2Var = null;
                                    }
                                    h44.y0(eVar, tLObject, z4, ps2Var, null);
                                    i9++;
                                }
                                h44Var2.A0(true);
                                if (size2 <= 1) {
                                    h44Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                h44Var2.dismiss();
                                e eVar2 = h44Var2.l1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    l47 d02 = l47.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.K;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) y40.g(1, arrayList6)) != null) {
                                        TLRPC.StickerSet stickerSet2 = tL_messages_stickerSet2.set;
                                        if (stickerSet2.masks) {
                                            i7 = 1;
                                        } else if (stickerSet2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                                            ((TLRPC.TL_messages_stickerSet) arrayList6.get(i10)).set.archived = false;
                                        }
                                        ?? r7 = new int[arrayList6.size()];
                                        int i11 = 0;
                                        while (i11 < arrayListArr2[i7].size()) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayListArr2[i7].get(i11);
                                            int i12 = i9;
                                            while (true) {
                                                if (i12 < arrayList6.size()) {
                                                    i8 = i9;
                                                    z6 = z7;
                                                    if (tL_messages_stickerSet3.set.id == ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.id) {
                                                        r7[i12] = i11;
                                                        arrayListArr2[i7].remove(i11);
                                                        d02.M.l(tL_messages_stickerSet3.set.id);
                                                        d02.N.l(tL_messages_stickerSet3.set.id);
                                                        d02.R.remove(tL_messages_stickerSet3.set.short_name);
                                                    } else {
                                                        i12++;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    i8 = i9;
                                                    z6 = z7;
                                                }
                                            }
                                            i11++;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        boolean z8 = i9;
                                        int i13 = z7;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i14 = d02.c0[i7];
                                        long[] jArr = d02.b0;
                                        int i15 = i7;
                                        long s = l47.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        v18 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        elb elbVar = new elb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        u41 u41Var = new u41(null, context, z8);
                                        u41Var.b = new gp6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        u41Var.c = new sx2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        elbVar.setButton(u41Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new nd6(u41Var, (byte) 23));
                                        }
                                        w41.g(eVar2, elbVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = h44Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            l47.d0(ztc.w0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                h44Var2.A0(false);
                                return;
                        }
                    }
                });
                F0(true);
                return;
            } else {
                textView.setVisibility(8);
                textView2.setVisibility(8);
                F0(false);
                return;
            }
        }
        d09Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        F0(false);
    }

    public final void E0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (cm.B(j6c.u0(j6c.b5, this.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (cm.B(j6c.s(j6c.u0(j6c.m8, this.K0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        cm.o3(this, z2);
    }

    public final void F0(boolean z) {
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
            i = cm.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.A1;
        gx gxVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = cm.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(cm.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(i83Var).start();
            ViewPropertyAnimator animate3 = gxVar.animate();
            if (!z3 && !z) {
                f7 = cm.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(i83Var).start();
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
                M = cm.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(cm.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = cm.M(68.0f) - f5;
            }
            gxVar.setTranslationY(f7);
        }
        this.I1 = z;
    }

    @Override
    public final int J() {
        int measuredHeight;
        int i = 0;
        gx gxVar = this.p1;
        if (gxVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = gxVar.getMeasuredHeight();
        }
        int x0 = measuredHeight - x0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return cm.M(8.0f) + x0 + i + cm.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d44 d44Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == v18.z0) {
            int i3 = 0;
            while (true) {
                gx gxVar = this.p1;
                if (i3 < gxVar.getChildCount()) {
                    View childAt = gxVar.getChildAt(i3);
                    if ((childAt instanceof d44) && (tL_messages_stickerSet = (d44Var = (d44) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        d44Var.a(l47.d0(this.a).D0(d44Var.r.set.id, true), true);
                    }
                    i3++;
                } else {
                    D0();
                    return;
                }
            }
        }
    }

    @Override
    public void dismiss() {
        z34 z34Var = this.o1;
        if (z34Var != null && z34Var.s) {
            z34Var.s = false;
            z34Var.invalidate();
        }
        super.dismiss();
        u34 u34Var = this.n1;
        if (u34Var != null) {
            v18.f(u34Var.d).n(u34Var, v18.D0);
        }
        v18.e().k(v18.m1, 4);
    }

    @Override
    public final void k0() {
        Boolean bool;
        try {
            super.k0();
            ql2 ql2Var = this.y1;
            if (ql2Var != null) {
                ql2Var.b(j6c.u0(j6c.xi, this.K0));
            }
            z34 z34Var = this.o1;
            if (z34Var != null && (bool = z34Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.a).b(this, v18.z0);
    }

    @Override
    public final void onBackPressed() {
        if (n03.e().E) {
            n03.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.a).n(this, v18.z0);
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        ot1 ot1Var;
        super.show();
        y34 y34Var = new y34(this);
        this.q1 = y34Var;
        this.p1.setAdapter(y34Var);
        v18.e().k(v18.l1, 4);
        u34 u34Var = this.n1;
        if (!u34Var.e) {
            u34Var.e = true;
            h44 h44Var = u34Var.f;
            int i = u34Var.d;
            u34Var.b = new ArrayList(u34Var.a.size());
            u34Var.c = new ArrayList[u34Var.a.size()];
            v18.f(i).b(u34Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < u34Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = l47.d0(i).m0((TLRPC.InputStickerSet) u34Var.a.get(i2), null, false, false, new py1(u34Var, zArr, (byte) 17));
                    if (u34Var.c.length == 1 && m0 != null && (stickerSet = m0.set) != null && !stickerSet.emojis) {
                        cm.f3(new e44(u34Var, (byte) 0));
                        Context context = h44Var.getContext();
                        e eVar = h44Var.l1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) u34Var.a.get(i2);
                        e eVar2 = h44Var.l1;
                        if (eVar2 instanceof zw1) {
                            ot1Var = ((zw1) eVar2).d0;
                        } else {
                            ot1Var = null;
                        }
                        new lmb(context, eVar, inputStickerSet, null, ot1Var, h44Var.K0).show();
                    } else {
                        u34Var.b.add(m0);
                        u34Var.a(i2, m0);
                        i2++;
                    }
                } else {
                    h44 h44Var2 = u34Var.h;
                    h44Var2.D0();
                    gx gxVar = h44Var2.p1;
                    if (gxVar != null && gxVar.getAdapter() != null) {
                        gxVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.l1;
        if (eVar3 == null) {
            currentAccount = ztc.w0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        l47.d0(currentAccount).D(5);
    }

    public final int x0() {
        if (this.b == null) {
            return 0;
        }
        gx gxVar = this.p1;
        if (gxVar != null && gxVar.getChildCount() >= 1) {
            View childAt = gxVar.getChildAt(0);
            q92 q92Var = this.m1;
            if (childAt != q92Var) {
                return this.b.getPaddingTop();
            }
            return q92Var.getBottom() + ((int) gxVar.getY());
        }
        return this.b.getPaddingTop();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public void B0() {
    }

    public void A0(boolean z) {
    }
}
