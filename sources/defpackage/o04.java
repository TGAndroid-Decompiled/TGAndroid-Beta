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
public class o04 extends ky0 implements as7 {
    public static Pattern L1;
    public int A1;
    public int B1;
    public final tm C1;
    public final zz3 D1;
    public int E1;
    public boolean F1;
    public long G1;
    public ValueAnimator H1;
    public boolean I1;
    public PorterDuffColorFilter J1;
    public int K1;
    public LongSparseArray h1;
    public final e i1;
    public final h82 j1;
    public final a04 k1;
    public final g04 l1;
    public final tw m1;
    public e04 n1;
    public final View o1;
    public final FrameLayout p1;
    public final TextView q1;
    public final TextView r1;
    public final up8 s1;
    public final m95 t1;
    public final e07 u1;
    public final sj2 v1;
    public m8 w1;
    public final boolean x1;
    public boolean y1;
    public float z1;

    public o04(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.stb r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o04.<init>(org.telegram.ui.ActionBar.e, android.content.Context, stb, java.util.ArrayList):void");
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final pq2 pq2Var, final xx3 xx3Var) {
        int currentAccount;
        final View fragmentView;
        final TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.StickerSet stickerSet = null;
        if (eVar == null) {
            currentAccount = ygc.t0;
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
                Runnable runnable = (Runnable) hw6.d0(i).U.f(stickerSet2.id);
                if (runnable != null) {
                    runnable.run();
                    if (pq2Var != null) {
                        pq2Var.a(Boolean.TRUE);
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
                        final pq2 pq2Var2 = pq2Var;
                        final xx3 xx3Var2 = xx3Var;
                        ol.d3(new Runnable() {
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
                                pq2 pq2Var3 = pq2Var2;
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
                                            t31.g(eVar3, new g9b(context, tLObject3, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject4 instanceof TLRPC.TL_messages_stickerSetInstallResultArchive) {
                                            hw6.d0(i4).D1(eVar3, true, i3, (TLRPC.TL_messages_stickerSetInstallResultArchive) tLObject4);
                                        }
                                        if (pq2Var3 != null) {
                                            pq2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), pf6.M0(2131751062, null), 0).show();
                                        if (pq2Var3 != null) {
                                            pq2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (pq2Var3 != null) {
                                        pq2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    ve4.g(e, true);
                                }
                                hw6.d0(i4).d1(i3, false, true, false, new wl3(xx3Var2, (byte) 6));
                            }
                        });
                    }
                });
            }
        }
    }

    public final void C0() {
        e eVar = this.i1;
        if (eVar != null) {
            new dq8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).t0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        ArrayList arrayList;
        boolean z;
        int i;
        TLRPC.StickerSet stickerSet;
        if (this.p1 == null) {
            return;
        }
        a04 a04Var = this.k1;
        if (a04Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(a04Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        hw6 d0 = hw6.d0(this.a);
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
        if (a04Var.a != null && arrayList.size() == a04Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.I1 && z && this.H1 == null) {
            this.H1 = ValueAnimator.ofFloat(this.z1, 1.0f);
            this.b.getY();
            this.H1.addUpdateListener(new gt1(this, (byte) 22));
            this.H1.setDuration(250L);
            this.H1.setInterpolator(j63.h);
            this.H1.start();
        }
        this.I1 = z;
        tw twVar = this.m1;
        if (!z) {
            twVar.setAlpha(0.0f);
        } else if (this.E1 >= 0) {
            int K0 = this.t1.K0();
            int E = this.n1.E(this.E1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                e07 e07Var = this.u1;
                e07Var.b = i;
                e07Var.o(E, (ol.q.y / 2) - ol.M(170.0f), false, false);
            } else {
                twVar.C0(E);
            }
            this.A1 = this.n1.E(this.E1);
            e04 e04Var = this.n1;
            int i5 = this.E1;
            o04 o04Var = e04Var.c;
            boolean z2 = o04Var.y1;
            a04 a04Var2 = o04Var.k1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = a04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (a04Var2.c.length > 1) {
                    size = Math.min(o04Var.t1.J << 1, size);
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
            this.C1.e(true, 1.0f);
            twVar.invalidate();
            this.E1 = -1;
        }
        boolean z3 = this.I1;
        up8 up8Var = this.s1;
        TextView textView = this.q1;
        TextView textView2 = this.r1;
        if (z3 && !this.x1) {
            up8Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(pf6.G(((TLRPC.TL_messages_stickerSet) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(pf6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final o04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        pq2 pq2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        o04 o04Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList4;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = o04Var2.i1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        pq2Var = new pq2(o04Var2, iArr, size2, arrayList5);
                                    } else {
                                        pq2Var = null;
                                    }
                                    o04.z0(eVar, tLObject, z4, pq2Var, null);
                                    i9++;
                                }
                                o04Var2.A0(true);
                                if (size2 <= 1) {
                                    o04Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                o04Var2.dismiss();
                                e eVar2 = o04Var2.i1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    hw6 d02 = hw6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) z00.g(1, arrayList6)) != null) {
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
                                        long s = hw6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        es7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(61, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        g9b g9bVar = new g9b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        r31 r31Var = new r31(null, context, z8);
                                        r31Var.b = new gh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        r31Var.c = new sv2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        g9bVar.setButton(r31Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new qc6(r31Var, (byte) 19));
                                        }
                                        t31.g(eVar2, g9bVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = o04Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            hw6.d0(ygc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                o04Var2.A0(false);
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
                    textView2.setText(pf6.G(((TLRPC.TL_messages_stickerSet) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(pf6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final o04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        pq2 pq2Var;
                        boolean z5;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2;
                        int i7;
                        int i8;
                        boolean z6;
                        byte b = r3;
                        o04 o04Var2 = this.b;
                        int i9 = 0;
                        boolean z7 = true;
                        switch (b) {
                            case 0:
                                ArrayList arrayList5 = arrayList2;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                while (i9 < arrayList5.size()) {
                                    e eVar = o04Var2.i1;
                                    TLObject tLObject = (TLObject) arrayList5.get(i9);
                                    if (size2 == 1) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (size2 > 1) {
                                        pq2Var = new pq2(o04Var2, iArr, size2, arrayList5);
                                    } else {
                                        pq2Var = null;
                                    }
                                    o04.z0(eVar, tLObject, z4, pq2Var, null);
                                    i9++;
                                }
                                o04Var2.A0(true);
                                if (size2 <= 1) {
                                    o04Var2.dismiss();
                                    return;
                                }
                                return;
                            default:
                                o04Var2.dismiss();
                                e eVar2 = o04Var2.i1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    hw6 d02 = hw6.d0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = d02.H;
                                    if (!arrayList6.isEmpty() && (tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) z00.g(1, arrayList6)) != null) {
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
                                        long s = hw6.s(arrayList7);
                                        jArr[i15] = s;
                                        d02.N1(i15, i14, s, arrayList7);
                                        es7 notificationCenter = d02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i15);
                                        objArr[i13] = Boolean.TRUE;
                                        notificationCenter.k(61, objArr);
                                        for (int i16 = z8 ? 1 : 0; i16 < arrayList6.size(); i16++) {
                                            d02.i1(((TLRPC.TL_messages_stickerSet) arrayList6.get(i16)).set.id, i13);
                                        }
                                        g9b g9bVar = new g9b(context, tL_messages_stickerSet2, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r15 = new boolean[i13];
                                        r31 r31Var = new r31(null, context, z8);
                                        r31Var.b = new gh6(d02, r15, arrayList6, i15, r7, (byte) 1);
                                        r31Var.c = new sv2(d02, (boolean[]) r15, arrayList6, context, eVar2, i15);
                                        g9bVar.setButton(r31Var);
                                        for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                                            d02.U.k(((TLRPC.TL_messages_stickerSet) arrayList6.get(i17)).set.id, new qc6(r31Var, (byte) 19));
                                        }
                                        t31.g(eVar2, g9bVar, 2750).j();
                                    }
                                } else {
                                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i18);
                                        Context context2 = o04Var2.getContext();
                                        if (i18 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (tL_messages_stickerSet4 != null) {
                                            hw6.d0(ygc.t0).j2(context2, tL_messages_stickerSet4, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                o04Var2.A0(false);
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
        up8Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        F0(false);
    }

    public final void E0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (ol.B(xtb.v0(xtb.h5, this.H0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ol.B(xtb.v(xtb.v0(xtb.s8, this.H0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        ol.m3(this, z2);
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
        if (!this.F1 && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.r1.getVisibility() == 0) {
            i = ol.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.x1;
        tw twVar = this.m1;
        FrameLayout frameLayout = this.p1;
        View view = this.o1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = ol.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(ol.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(j63Var).start();
            ViewPropertyAnimator animate3 = twVar.animate();
            if (!z3 && !z) {
                f7 = ol.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(j63Var).start();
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
                M = ol.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(ol.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = ol.M(68.0f) - f5;
            }
            twVar.setTranslationY(f7);
        }
        this.F1 = z;
    }

    @Override
    public final int L() {
        int measuredHeight;
        int i = 0;
        tw twVar = this.m1;
        if (twVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = twVar.getMeasuredHeight();
        }
        int y0 = measuredHeight - y0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return ol.M(8.0f) + y0 + i + ol.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        k04 k04Var;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        if (i == es7.x0) {
            int i3 = 0;
            while (true) {
                tw twVar = this.m1;
                if (i3 < twVar.getChildCount()) {
                    View childAt = twVar.getChildAt(i3);
                    if ((childAt instanceof k04) && (tL_messages_stickerSet = (k04Var = (k04) childAt).r) != null && tL_messages_stickerSet.set != null) {
                        k04Var.a(hw6.d0(this.a).D0(k04Var.r.set.id, true), true);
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
        g04 g04Var = this.l1;
        if (g04Var != null && g04Var.x) {
            g04Var.x = false;
            g04Var.invalidate();
        }
        super.dismiss();
        a04 a04Var = this.k1;
        if (a04Var != null) {
            es7.f(a04Var.d).n(a04Var, es7.B0);
        }
        es7.e().k(es7.k1, 4);
    }

    @Override
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            sj2 sj2Var = this.v1;
            if (sj2Var != null) {
                sj2Var.b(xtb.v0(xtb.Fi, this.H0));
            }
            g04 g04Var = this.l1;
            if (g04Var != null && (bool = g04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.a).b(this, es7.x0);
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
        es7.f(this.a).n(this, es7.x0);
    }

    @Override
    public final void show() {
        int currentAccount;
        TLRPC.StickerSet stickerSet;
        ns1 ns1Var;
        super.show();
        e04 e04Var = new e04(this);
        this.n1 = e04Var;
        this.m1.setAdapter(e04Var);
        es7.e().k(es7.j1, 4);
        a04 a04Var = this.k1;
        if (!a04Var.e) {
            a04Var.e = true;
            o04 o04Var = a04Var.f;
            int i = a04Var.d;
            a04Var.b = new ArrayList(a04Var.a.size());
            a04Var.c = new ArrayList[a04Var.a.size()];
            es7.f(i).b(a04Var, 65);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < a04Var.c.length) {
                    TLRPC.TL_messages_stickerSet m0 = hw6.d0(i).m0((TLRPC.InputStickerSet) a04Var.a.get(i2), null, false, false, new ty1(a04Var, zArr, (byte) 16));
                    if (a04Var.c.length == 1 && m0 != null && (stickerSet = m0.set) != null && !stickerSet.emojis) {
                        ol.d3(new l04(a04Var, (byte) 0));
                        Context context = o04Var.getContext();
                        e eVar = o04Var.i1;
                        TLRPC.InputStickerSet inputStickerSet = (TLRPC.InputStickerSet) a04Var.a.get(i2);
                        e eVar2 = o04Var.i1;
                        if (eVar2 instanceof bw1) {
                            ns1Var = ((bw1) eVar2).a0;
                        } else {
                            ns1Var = null;
                        }
                        new nab(context, eVar, inputStickerSet, null, ns1Var, o04Var.H0).show();
                    } else {
                        a04Var.b.add(m0);
                        a04Var.a(i2, m0);
                        i2++;
                    }
                } else {
                    o04 o04Var2 = a04Var.h;
                    o04Var2.D0();
                    tw twVar = o04Var2.m1;
                    if (twVar != null && twVar.getAdapter() != null) {
                        twVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.i1;
        if (eVar3 == null) {
            currentAccount = ygc.t0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        hw6.d0(currentAccount).D(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        tw twVar = this.m1;
        if (twVar != null && twVar.getChildCount() >= 1) {
            View childAt = twVar.getChildAt(0);
            h82 h82Var = this.j1;
            if (childAt != h82Var) {
                return this.b.getPaddingTop();
            }
            return h82Var.getBottom() + ((int) twVar.getY());
        }
        return this.b.getPaddingTop();
    }

    @Override
    public final boolean z() {
        return false;
    }

    public void A0(boolean z) {
    }

    public void B0() {
    }
}
