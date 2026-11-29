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
public class qz3 extends my0 implements kp7 {
    public static Pattern P1;
    public m8 A1;
    public final boolean B1;
    public boolean C1;
    public float D1;
    public int E1;
    public int F1;
    public final mn G1;
    public final bz3 H1;
    public int I1;
    public boolean J1;
    public long K1;
    public ValueAnimator L1;
    public boolean M1;
    public PorterDuffColorFilter N1;
    public int O1;
    public LongSparseArray l1;
    public final e m1;
    public final w72 n1;
    public final cz3 o1;
    public final iz3 p1;
    public final hx q1;
    public gz3 r1;
    public final View s1;
    public final FrameLayout t1;
    public final TextView u1;
    public final TextView v1;
    public final an8 w1;
    public final m75 x1;
    public final ey6 y1;
    public final kj2 z1;

    public qz3(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.wqb r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qz3.<init>(org.telegram.ui.ActionBar.e, android.content.Context, wqb, java.util.ArrayList):void");
    }

    public static void F0(final e eVar, TLObject tLObject, final boolean z, final fq2 fq2Var, final zw3 zw3Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = aec.t0;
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
                Runnable runnable = (Runnable) iu6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (fq2Var != null) {
                        fq2Var.a(Boolean.TRUE);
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
                        final fq2 fq2Var2 = fq2Var;
                        final zw3 zw3Var2 = zw3Var;
                        hm.c3(new Runnable() {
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
                                fq2 fq2Var3 = fq2Var2;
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
                                            v31.g(eVar3, new i6b(context, tLObject3, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            iu6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                                        }
                                        if (fq2Var3 != null) {
                                            fq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), nd6.M0(2131751038, null), 0).show();
                                        if (fq2Var3 != null) {
                                            fq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (fq2Var3 != null) {
                                        fq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    fd4.g(e, true);
                                }
                                iu6.d0(i4).d1(i3, false, true, false, new gl3(zw3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final int E0() {
        if (this.b == null) {
            return 0;
        }
        hx hxVar = this.q1;
        if (hxVar != null && hxVar.getChildCount() >= 1) {
            View childAt = hxVar.getChildAt(0);
            w72 w72Var = this.n1;
            if (childAt != w72Var) {
                return this.b.getPaddingTop();
            }
            return w72Var.getBottom() + ((int) hxVar.getY());
        }
        return this.b.getPaddingTop();
    }

    public final void I0() {
        e eVar = this.m1;
        if (eVar != null) {
            new jn8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void J0() {
        ArrayList arrayList;
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        if (this.t1 == null) {
            return;
        }
        cz3 cz3Var = this.o1;
        if (cz3Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(cz3Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        iu6 d0 = iu6.d0(this.a);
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
        if (cz3Var.a != null && arrayList.size() == cz3Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.M1 && z && this.L1 == null) {
            this.L1 = ValueAnimator.ofFloat(this.D1, 1.0f);
            this.b.getY();
            this.L1.addUpdateListener(new ft1(this, (byte) 20));
            this.L1.setDuration(250L);
            this.L1.setInterpolator(r53.h);
            this.L1.start();
        }
        this.M1 = z;
        hx hxVar = this.q1;
        if (!z) {
            hxVar.setAlpha(0.0f);
        } else if (this.I1 >= 0) {
            int K0 = this.x1.K0();
            int E = this.r1.E(this.I1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                ey6 ey6Var = this.y1;
                ey6Var.b = i;
                ey6Var.m(E, (hm.q.y / 2) - hm.L(170.0f), false, false);
            } else {
                hxVar.A0(E);
            }
            this.E1 = this.r1.E(this.I1);
            gz3 gz3Var = this.r1;
            int i5 = this.I1;
            qz3 qz3Var = gz3Var.c;
            boolean z2 = qz3Var.C1;
            cz3 cz3Var2 = qz3Var.o1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = cz3Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (cz3Var2.c.length > 1) {
                    size = Math.min(qz3Var.x1.J << 1, size);
                }
                if (i6 == i5) {
                    i4 = i4 + size + 1;
                    break;
                } else {
                    i4 += size + 2;
                    i6++;
                }
            }
            this.F1 = i4;
            this.G1.e(true, 1.0f);
            hxVar.invalidate();
            this.I1 = -1;
        }
        boolean z3 = this.M1;
        an8 an8Var = this.w1;
        TextView textView = this.u1;
        TextView textView2 = this.v1;
        if (z3 && !this.B1) {
            an8Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(nd6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(nd6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final qz3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        fq2 fq2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        qz3 qz3Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList4;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = qz3Var2.m1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        fq2Var = new fq2(qz3Var2, iArr, size2, arrayList5);
                                    } else {
                                        fq2Var = null;
                                    }
                                    qz3.F0(eVar, tLObject, z4, fq2Var, null);
                                    i9++;
                                }
                                qz3Var2.G0(true);
                                if (size2 <= 1) {
                                    qz3Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                qz3Var2.dismiss();
                                e eVar2 = qz3Var2.m1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    iu6 d02 = iu6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b10.g(1, arrayList6)) != null) {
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
                                                        d02.J.l(tL_messages_stickerSet3.set.id);
                                                        d02.K.l(tL_messages_stickerSet3.set.id);
                                                        d02.O.remove(tL_messages_stickerSet3.set.short_name);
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
                                        int i14 = d02.Z[i7];
                                        long[] jArr = d02.Y;
                                        int i15 = i7;
                                        long s = iu6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        op7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(61, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        i6b i6bVar = new i6b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        t31 t31Var = new t31(null, context, z8);
                                        t31Var.b = new ef6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        t31Var.c = new bv2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        i6bVar.setButton(t31Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new z76(t31Var, (byte) 20));
                                        }
                                        v31.g(eVar2, i6bVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = qz3Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            iu6.d0(aec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                qz3Var2.G0(false);
                                return;
                        }
                    }
                });
                L0(true);
                return;
            } else if (arrayList2.size() > 0) {
                textView.setVisibility(8);
                textView2.setVisibility(0);
                if (arrayList2.size() == 1) {
                    textView2.setText(nd6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(nd6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final qz3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        fq2 fq2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        qz3 qz3Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList2;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = qz3Var2.m1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        fq2Var = new fq2(qz3Var2, iArr, size2, arrayList5);
                                    } else {
                                        fq2Var = null;
                                    }
                                    qz3.F0(eVar, tLObject, z4, fq2Var, null);
                                    i9++;
                                }
                                qz3Var2.G0(true);
                                if (size2 <= 1) {
                                    qz3Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                qz3Var2.dismiss();
                                e eVar2 = qz3Var2.m1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    iu6 d02 = iu6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) b10.g(1, arrayList6)) != null) {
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
                                                        d02.J.l(tL_messages_stickerSet3.set.id);
                                                        d02.K.l(tL_messages_stickerSet3.set.id);
                                                        d02.O.remove(tL_messages_stickerSet3.set.short_name);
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
                                        int i14 = d02.Z[i7];
                                        long[] jArr = d02.Y;
                                        int i15 = i7;
                                        long s = iu6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        op7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(61, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        i6b i6bVar = new i6b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        t31 t31Var = new t31(null, context, z8);
                                        t31Var.b = new ef6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        t31Var.c = new bv2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        i6bVar.setButton(t31Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new z76(t31Var, (byte) 20));
                                        }
                                        v31.g(eVar2, i6bVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = qz3Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            iu6.d0(aec.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                qz3Var2.G0(false);
                                return;
                        }
                    }
                });
                L0(true);
                return;
            } else {
                textView.setVisibility(8);
                textView2.setVisibility(8);
                L0(false);
                return;
            }
        }
        an8Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        L0(false);
    }

    public final void K0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (hm.B(brb.v0(brb.h5, this.J0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (hm.B(brb.v(brb.v0(brb.s8, this.J0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        hm.l3(this, z2);
    }

    public final void L0(boolean z) {
        boolean z2;
        float f;
        float L;
        float f2;
        float L2;
        float f3;
        float f4;
        int i = 0;
        if (!this.J1 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.v1.getVisibility() == 0) {
            i = hm.L(19.0f);
        }
        float f5 = i;
        boolean z3 = this.B1;
        hx hxVar = this.q1;
        FrameLayout frameLayout = this.t1;
        View view = this.s1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                L2 = f5;
            } else {
                L2 = hm.L(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(L2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(hm.L(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(r53Var).start();
            ViewPropertyAnimator animate3 = hxVar.animate();
            if (!z3 && !z) {
                f7 = hm.L(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(r53Var).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            frameLayout.setAlpha(f);
            if (z) {
                L = f5;
            } else {
                L = hm.L(16.0f);
            }
            frameLayout.setTranslationY(L);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(hm.L(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = hm.L(68.0f) - f5;
            }
            hxVar.setTranslationY(f7);
        }
        this.J1 = z;
    }

    @Override
    public final int P() {
        int measuredHeight;
        int i = 0;
        hx hxVar = this.q1;
        if (hxVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = hxVar.getMeasuredHeight();
        }
        int E0 = measuredHeight - E0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return hm.L(8.0f) + E0 + i + hm.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mz3 mz3Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == op7.x0) {
            int i3 = 0;
            while (true) {
                hx hxVar = this.q1;
                if (i3 < hxVar.getChildCount()) {
                    View childAt = hxVar.getChildAt(i3);
                    if ((childAt instanceof mz3) && (tL_messages_stickerSet = (mz3Var = (mz3) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        mz3Var.a(iu6.d0(this.a).D0(mz3Var.r.set.id, true), true);
                    }
                    i3++;
                } else {
                    J0();
                    return;
                }
            }
        }
    }

    @Override
    public void dismiss() {
        iz3 iz3Var = this.p1;
        if (iz3Var != null && iz3Var.x) {
            iz3Var.x = false;
            iz3Var.invalidate();
        }
        super.dismiss();
        cz3 cz3Var = this.o1;
        if (cz3Var != null) {
            op7.f(cz3Var.d).n(cz3Var, op7.B0);
        }
        op7.e().k(op7.k1, 4);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        op7.f(this.a).b(this, op7.x0);
    }

    @Override
    public final void onBackPressed() {
        if (xx2.e().E) {
            xx2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.a).n(this, op7.x0);
    }

    @Override
    public final void q0() {
        Boolean bool;
        try {
            super.q0();
            kj2 kj2Var = this.z1;
            if (kj2Var != null) {
                kj2Var.b(brb.v0(brb.Fi, this.J0));
            }
            iz3 iz3Var = this.p1;
            if (iz3Var != null && (bool = iz3Var.c) != null) {
                K0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        ns1 ns1Var;
        super.show();
        gz3 gz3Var = new gz3(this);
        this.r1 = gz3Var;
        this.q1.setAdapter(gz3Var);
        op7.e().k(op7.j1, 4);
        cz3 cz3Var = this.o1;
        if (!cz3Var.e) {
            cz3Var.e = true;
            qz3 qz3Var = cz3Var.f;
            int i = cz3Var.d;
            cz3Var.b = new ArrayList(cz3Var.a.size());
            cz3Var.c = new ArrayList[cz3Var.a.size()];
            op7.f(i).b(cz3Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < cz3Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = iu6.d0(i).m0((TLRPC.InputStickerSet) cz3Var.a.get(i2), null, false, false, new ox1(cz3Var, zArr, (byte) 17));
                    if (cz3Var.c.length == 1 && m0 != null && (stickerSet = m0.set) != null && !stickerSet.emojis) {
                        hm.c3(new nz3(cz3Var, (byte) 0));
                        Context context = qz3Var.getContext();
                        e eVar = qz3Var.m1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) cz3Var.a.get(i2);
                        e eVar2 = qz3Var.m1;
                        if (eVar2 instanceof zv1) {
                            ns1Var = ((zv1) eVar2).a0;
                        } else {
                            ns1Var = null;
                        }
                        new p7b(context, eVar, inputStickerSet, null, ns1Var, qz3Var.J0).show();
                    } else {
                        cz3Var.b.add(m0);
                        cz3Var.a(i2, m0);
                        i2++;
                    }
                } else {
                    qz3 qz3Var2 = cz3Var.h;
                    qz3Var2.J0();
                    hx hxVar = qz3Var2.q1;
                    if (hxVar != null && hxVar.getAdapter() != null) {
                        hxVar.getAdapter().f();
                    }
                }
            }
        }
        J0();
        e eVar3 = this.m1;
        if (eVar3 == null) {
            currentAccount = aec.t0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        iu6.d0(currentAccount).D(5);
    }

    public void H0() {
    }

    public void G0(boolean z) {
    }
}
