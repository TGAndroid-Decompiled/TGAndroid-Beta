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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public class f24 extends dz0 implements ax7 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final sn F1;
    public final s14 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final h82 m1;
    public final t14 n1;
    public final x14 o1;
    public final qx p1;
    public w14 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final uu8 v1;
    public final pd5 w1;
    public final t37 x1;
    public final yj2 y1;
    public m8 z1;

    public f24(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.ule r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f24.<init>(org.telegram.ui.ActionBar.e, android.content.Context, ule, java.util.ArrayList):void");
    }

    public static void A0(final e eVar, TLObject tLObject, final boolean z, final wq2 wq2Var, final xy3 xy3Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = t9f.w0;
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
                Runnable runnable = (Runnable) zz6.e0(i).X.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (wq2Var != null) {
                        wq2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                ?? tLMethod = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLMethod.stickerset = tLObject2;
                tLObject2.id = stickerSet2.id;
                tLObject2.access_hash = stickerSet2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(final TLObject tLObject3, final TLRPC.TL_error tL_error) {
                        final TLRPC.StickerSet stickerSet3 = TLRPC.StickerSet.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                        final int i2 = i;
                        final wq2 wq2Var2 = wq2Var;
                        final xy3 xy3Var2 = xy3Var;
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                int i3;
                                TLObject tLObject4;
                                TLObject tLObject5 = tLObject3;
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
                                wq2 wq2Var3 = wq2Var2;
                                try {
                                    if (tL_error2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject6 = tL_messages_stickerSet2;
                                            if (tLObject6 == null) {
                                                tLObject4 = stickerSet4;
                                            } else {
                                                tLObject4 = tLObject6;
                                            }
                                            o41.g(eVar3, new gdb(context, tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject5 instanceof vgd) {
                                            zz6.e0(i4).E1(eVar3, true, i3, (vgd) tLObject5);
                                        }
                                        if (wq2Var3 != null) {
                                            wq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), fj6.M0(2131751028, null), 0).show();
                                        if (wq2Var3 != null) {
                                            wq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (wq2Var3 != null) {
                                        wq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ug4.g(e, true);
                                }
                                zz6.e0(i4).e1(i3, false, true, false, new fn3(xy3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    public final void D0() {
        e eVar = this.l1;
        if (eVar != null) {
            new dv8(eVar, 11, false).show();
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
        t14 t14Var = this.n1;
        if (t14Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(t14Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        zz6 e0 = zz6.e0(this.a);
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
        if (t14Var.a != null && arrayList.size() == t14Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new jt1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(i63.h);
            this.K1.start();
        }
        this.L1 = z;
        qx qxVar = this.p1;
        if (!z) {
            qxVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                t37 t37Var = this.x1;
                t37Var.b = i;
                t37Var.d(E, (nm.q.y / 2) - nm.M(170.0f), false, false);
            } else {
                qxVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            w14 w14Var = this.q1;
            int i5 = this.H1;
            f24 f24Var = w14Var.c;
            boolean z2 = f24Var.B1;
            t14 t14Var2 = f24Var.n1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = t14Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (t14Var2.c.length > 1) {
                    size = Math.min(f24Var.w1.J << 1, size);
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
            qxVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        uu8 uu8Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (z3 && !this.A1) {
            uu8Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(fj6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(fj6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final f24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        wq2 wq2Var;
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
                                    f24 f24Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = f24Var2.l1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            wq2Var = new wq2(f24Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            wq2Var = null;
                                        }
                                        f24.A0(eVar, tLObject, z4, wq2Var, null);
                                        i10++;
                                    } else {
                                        f24Var2.B0(true);
                                        if (size2 <= 1) {
                                            f24Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                f24 f24Var3 = this.b;
                                f24Var3.dismiss();
                                e eVar2 = f24Var3.l1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    zz6 e02 = zz6.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.K;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) h50.g(1, arrayList6)) != null) {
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
                                        long t = zz6.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        ex7 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                        }
                                        gdb gdbVar = new gdb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        m41 m41Var = new m41(null, context, z8);
                                        m41Var.b = new wk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        m41Var.c = new wv2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        gdbVar.setButton(m41Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new yv6(m41Var, (byte) 3));
                                        }
                                        o41.g(eVar2, gdbVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                        Context context2 = f24Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            zz6.e0(t9f.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                f24Var3.B0(false);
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
                    textView2.setText(fj6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(fj6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final f24 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        wq2 wq2Var;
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
                                    f24 f24Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = f24Var2.l1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            wq2Var = new wq2(f24Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            wq2Var = null;
                                        }
                                        f24.A0(eVar, tLObject, z4, wq2Var, null);
                                        i10++;
                                    } else {
                                        f24Var2.B0(true);
                                        if (size2 <= 1) {
                                            f24Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                f24 f24Var3 = this.b;
                                f24Var3.dismiss();
                                e eVar2 = f24Var3.l1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    zz6 e02 = zz6.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.K;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) h50.g(1, arrayList6)) != null) {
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
                                        long t = zz6.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        ex7 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, i14);
                                        }
                                        gdb gdbVar = new gdb(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        m41 m41Var = new m41(null, context, z8);
                                        m41Var.b = new wk6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        m41Var.c = new wv2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        gdbVar.setButton(m41Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.X.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i18)).set.id, new yv6(m41Var, (byte) 3));
                                        }
                                        o41.g(eVar2, gdbVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i19);
                                        Context context2 = f24Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            zz6.e0(t9f.w0).k2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                f24Var3.B0(false);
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
        uu8Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        G0(false);
    }

    public final void F0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (nm.B(yle.u0(yle.b5, this.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (nm.B(yle.s(yle.u0(yle.m8, this.K0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        nm.q3(this, z2);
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
            i = nm.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.A1;
        qx qxVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = nm.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(nm.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(i63Var).start();
            ViewPropertyAnimator animate3 = qxVar.animate();
            if (!z3 && !z) {
                f7 = nm.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(i63Var).start();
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
                M = nm.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(nm.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = nm.M(68.0f) - f5;
            }
            qxVar.setTranslationY(f7);
        }
        this.I1 = z;
    }

    @Override
    public final int L() {
        int measuredHeight;
        int i = 0;
        qx qxVar = this.p1;
        if (qxVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = qxVar.getMeasuredHeight();
        }
        int z0 = measuredHeight - z0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return nm.M(8.0f) + z0 + i + nm.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        b24 b24Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == ex7.z0) {
            int i3 = 0;
            while (true) {
                qx qxVar = this.p1;
                if (i3 < qxVar.getChildCount()) {
                    View childAt = qxVar.getChildAt(i3);
                    if ((childAt instanceof b24) && (tL_messages_stickerSet = (b24Var = (b24) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        b24Var.a(zz6.e0(this.a).E0(b24Var.r.set.id, true), true);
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
        x14 x14Var = this.o1;
        if (x14Var != null && x14Var.s) {
            x14Var.s = false;
            x14Var.invalidate();
        }
        super.dismiss();
        t14 t14Var = this.n1;
        if (t14Var != null) {
            ex7.f(t14Var.d).n(t14Var, ex7.D0);
        }
        ex7.e().k(ex7.m1, 4);
    }

    @Override
    public final void m0() {
        Boolean bool;
        try {
            super.m0();
            yj2 yj2Var = this.y1;
            if (yj2Var != null) {
                yj2Var.b(yle.u0(yle.xi, this.K0));
            }
            x14 x14Var = this.o1;
            if (x14Var != null && (bool = x14Var.c) != null) {
                F0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.z0);
    }

    @Override
    public final void onBackPressed() {
        if (oy2.e().E) {
            oy2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.z0);
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        ts1 ts1Var;
        super.show();
        w14 w14Var = new w14(this);
        this.q1 = w14Var;
        this.p1.setAdapter(w14Var);
        ex7.e().k(ex7.l1, 4);
        t14 t14Var = this.n1;
        if (!t14Var.e) {
            t14Var.e = true;
            f24 f24Var = t14Var.f;
            int i = t14Var.d;
            t14Var.b = new ArrayList(t14Var.a.size());
            t14Var.c = new ArrayList[t14Var.a.size()];
            ex7.f(i).b(t14Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < t14Var.c.length) {
                    TLRPC.TL_messages_stickerSet n0 = zz6.e0(i).n0((oac) t14Var.a.get(i2), null, false, false, new ox1(t14Var, zArr, (byte) 18));
                    if (t14Var.c.length == 1 && n0 != null && (stickerSet = n0.set) != null && !stickerSet.emojis) {
                        nm.h3(new c24(t14Var, (byte) 0));
                        Context context = f24Var.getContext();
                        e eVar = f24Var.l1;
                        oac oacVar = (oac) t14Var.a.get(i2);
                        e eVar2 = f24Var.l1;
                        if (eVar2 instanceof yv1) {
                            ts1Var = ((yv1) eVar2).e0;
                        } else {
                            ts1Var = null;
                        }
                        new meb(context, eVar, oacVar, null, ts1Var, f24Var.K0).show();
                    } else {
                        t14Var.b.add(n0);
                        t14Var.a(i2, n0);
                        i2++;
                    }
                } else {
                    f24 f24Var2 = t14Var.h;
                    f24Var2.E0();
                    qx qxVar = f24Var2.p1;
                    if (qxVar != null && qxVar.getAdapter() != null) {
                        qxVar.getAdapter().f();
                    }
                }
            }
        }
        E0();
        e eVar3 = this.l1;
        if (eVar3 == null) {
            currentAccount = t9f.w0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        zz6.e0(currentAccount).E(5);
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final int z0() {
        if (this.b == null) {
            return 0;
        }
        qx qxVar = this.p1;
        if (qxVar != null && qxVar.getChildCount() >= 1) {
            View childAt = qxVar.getChildAt(0);
            h82 h82Var = this.m1;
            if (childAt != h82Var) {
                return this.b.getPaddingTop();
            }
            return h82Var.getBottom() + ((int) qxVar.getY());
        }
        return this.b.getPaddingTop();
    }

    public void C0() {
    }

    public void B0(boolean z) {
    }
}
