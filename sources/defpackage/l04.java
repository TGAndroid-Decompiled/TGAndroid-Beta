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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public class l04 extends sy0 implements ss7 {
    public static Pattern O1;
    public final boolean A1;
    public boolean B1;
    public float C1;
    public int D1;
    public int E1;
    public final un F1;
    public final b04 G1;
    public int H1;
    public boolean I1;
    public long J1;
    public ValueAnimator K1;
    public boolean L1;
    public PorterDuffColorFilter M1;
    public int N1;
    public LongSparseArray k1;
    public final e l1;
    public final b72 m1;
    public final c04 n1;
    public final e04 o1;
    public final mx p1;
    public d04 q1;
    public final View r1;
    public final FrameLayout s1;
    public final TextView t1;
    public final TextView u1;
    public final xp8 v1;
    public final va5 w1;
    public final vz6 x1;
    public final mi2 y1;
    public o8 z1;

    public l04(org.telegram.ui.ActionBar.e r21, android.content.Context r22, defpackage.wue r23, java.util.ArrayList r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l04.<init>(org.telegram.ui.ActionBar.e, android.content.Context, wue, java.util.ArrayList):void");
    }

    public static void z0(final e eVar, TLObject tLObject, final boolean z, final hp2 hp2Var, final xx3 xx3Var) {
        int currentAccount;
        final View fragmentView;
        final dpd dpdVar;
        rzc rzcVar = null;
        if (eVar == null) {
            currentAccount = zhf.w0;
            fragmentView = null;
        } else {
            currentAccount = eVar.getCurrentAccount();
            fragmentView = eVar.getFragmentView();
        }
        final int i = currentAccount;
        if (tLObject != null) {
            if (tLObject instanceof dpd) {
                dpdVar = (dpd) tLObject;
            } else {
                dpdVar = null;
            }
            if (dpdVar != null) {
                rzcVar = dpdVar.set;
            } else if (tLObject instanceof rzc) {
                rzcVar = (rzc) tLObject;
            }
            final rzc rzcVar2 = rzcVar;
            if (rzcVar2 != null) {
                Runnable runnable = (Runnable) cw6.e0(i).X.f(rzcVar2.id);
                if (runnable != null) {
                    runnable.run();
                    if (hp2Var != null) {
                        hp2Var.a(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                ?? tLMethod = new TLMethod();
                ?? tLObject2 = new TLObject();
                tLMethod.stickerset = tLObject2;
                tLObject2.id = rzcVar2.id;
                tLObject2.access_hash = rzcVar2.access_hash;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new RequestDelegate() {
                    @Override
                    public final void run(final TLObject tLObject3, final jxb jxbVar) {
                        final rzc rzcVar3 = rzc.this;
                        final boolean z2 = z;
                        final View view = fragmentView;
                        final e eVar2 = eVar;
                        final dpd dpdVar2 = dpdVar;
                        final int i2 = i;
                        final hp2 hp2Var2 = hp2Var;
                        final xx3 xx3Var2 = xx3Var;
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                int i3;
                                TLObject tLObject4;
                                TLObject tLObject5 = tLObject3;
                                rzc rzcVar4 = rzc.this;
                                if (rzcVar4.masks) {
                                    i3 = 1;
                                } else if (rzcVar4.emojis) {
                                    i3 = 5;
                                } else {
                                    i3 = 0;
                                }
                                jxb jxbVar2 = jxbVar;
                                View view2 = view;
                                e eVar3 = eVar2;
                                int i4 = i2;
                                hp2 hp2Var3 = hp2Var2;
                                try {
                                    if (jxbVar2 == null) {
                                        if (z2 && view2 != null) {
                                            Context context = eVar3.getFragmentView().getContext();
                                            TLObject tLObject6 = dpdVar2;
                                            if (tLObject6 == null) {
                                                tLObject4 = rzcVar4;
                                            } else {
                                                tLObject4 = tLObject6;
                                            }
                                            c41.g(eVar3, new f6b(context, tLObject4, 1, 2, null, eVar3.getResourceProvider()), 1500).j();
                                        }
                                        if (tLObject5 instanceof fpd) {
                                            cw6.e0(i4).E1(eVar3, true, i3, (fpd) tLObject5);
                                        }
                                        if (hp2Var3 != null) {
                                            hp2Var3.a(Boolean.TRUE);
                                        }
                                    } else if (view2 != null) {
                                        Toast.makeText(eVar3.getFragmentView().getContext(), rf6.M0(2131751028, null), 0).show();
                                        if (hp2Var3 != null) {
                                            hp2Var3.a(Boolean.FALSE);
                                        }
                                    } else if (hp2Var3 != null) {
                                        hp2Var3.a(Boolean.FALSE);
                                    }
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                }
                                cw6.e0(i4).e1(i3, false, true, false, new ol3(xx3Var2, (byte) 6));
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
            new gq8(eVar, 11, false).show();
        } else if (getContext() instanceof LaunchActivity) {
            ((LaunchActivity) getContext()).u0(new PremiumPreviewFragment(0, null));
        }
    }

    public final void D0() {
        ArrayList arrayList;
        boolean z;
        int i;
        rzc rzcVar;
        if (this.s1 == null) {
            return;
        }
        c04 c04Var = this.n1;
        if (c04Var.b == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(c04Var.b);
        }
        int i2 = 0;
        while (i2 < arrayList.size()) {
            if (arrayList.get(i2) == null) {
                arrayList.remove(i2);
                i2--;
            }
            i2++;
        }
        cw6 e0 = cw6.e0(this.a);
        final ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            dpd dpdVar = (dpd) arrayList.get(i3);
            if (dpdVar != null && (rzcVar = dpdVar.set) != null) {
                if (!e0.E0(rzcVar.id, true)) {
                    arrayList3.add(dpdVar);
                } else {
                    arrayList2.add(dpdVar);
                }
            }
        }
        final ArrayList arrayList4 = new ArrayList(arrayList3);
        if (c04Var.a != null && arrayList.size() == c04Var.a.size()) {
            z = true;
        } else {
            z = false;
        }
        int i4 = 2;
        if (!this.L1 && z && this.K1 == null) {
            this.K1 = ValueAnimator.ofFloat(this.C1, 1.0f);
            this.b.getY();
            this.K1.addUpdateListener(new ls1(this, (byte) 23));
            this.K1.setDuration(250L);
            this.K1.setInterpolator(t43.h);
            this.K1.start();
        }
        this.L1 = z;
        mx mxVar = this.p1;
        if (!z) {
            mxVar.setAlpha(0.0f);
        } else if (this.H1 >= 0) {
            int K0 = this.w1.K0();
            int E = this.q1.E(this.H1);
            if (Math.abs(K0 - E) > 54) {
                if (K0 < E) {
                    i = 0;
                } else {
                    i = 1;
                }
                vz6 vz6Var = this.x1;
                vz6Var.b = i;
                vz6Var.d(E, (pm.q.y / 2) - pm.M(170.0f), false, false);
            } else {
                mxVar.E0(E);
            }
            this.D1 = this.q1.E(this.H1);
            d04 d04Var = this.q1;
            int i5 = this.H1;
            l04 l04Var = d04Var.c;
            boolean z2 = l04Var.B1;
            c04 c04Var2 = l04Var.n1;
            if (!z2) {
                i4 = 1;
            }
            int i6 = 0;
            while (true) {
                ArrayList[] arrayListArr = c04Var2.c;
                if (i6 >= arrayListArr.length) {
                    break;
                }
                int size = arrayListArr[i6].size();
                if (c04Var2.c.length > 1) {
                    size = Math.min(l04Var.w1.J << 1, size);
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
            mxVar.invalidate();
            this.H1 = -1;
        }
        boolean z3 = this.L1;
        xp8 xp8Var = this.v1;
        TextView textView = this.t1;
        TextView textView2 = this.u1;
        if (z3 && !this.A1) {
            xp8Var.setVisibility(4);
            if (arrayList4.size() > 0) {
                textView.setVisibility(0);
                textView2.setVisibility(8);
                if (arrayList4.size() == 1) {
                    textView.setText(rf6.G(((dpd) arrayList4.get(0)).documents.size(), "AddManyEmojiCount", new Object[0]));
                } else {
                    textView.setText(rf6.G(arrayList4.size(), "AddManyEmojiPacksCount", new Object[0]));
                }
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final l04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        hp2 hp2Var;
                        boolean z5;
                        dpd dpdVar2;
                        int i7;
                        boolean z6;
                        int i8;
                        dpd dpdVar3;
                        boolean z7 = true;
                        int i9 = 0;
                        switch (r3) {
                            case 0:
                                ArrayList arrayList5 = arrayList4;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                int i10 = 0;
                                while (true) {
                                    int size3 = arrayList5.size();
                                    l04 l04Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = l04Var2.l1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            hp2Var = new hp2(l04Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            hp2Var = null;
                                        }
                                        l04.z0(eVar, tLObject, z4, hp2Var, null);
                                        i10++;
                                    } else {
                                        l04Var2.A0(true);
                                        if (size2 <= 1) {
                                            l04Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                l04 l04Var3 = this.b;
                                l04Var3.dismiss();
                                e eVar2 = l04Var3.l1;
                                ArrayList arrayList6 = arrayList4;
                                if (eVar2 != null) {
                                    cw6 e02 = cw6.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.K;
                                    if (!arrayList6.isEmpty() && (dpdVar2 = (dpd) c50.g(1, arrayList6)) != null) {
                                        rzc rzcVar2 = dpdVar2.set;
                                        if (rzcVar2.masks) {
                                            i7 = 1;
                                        } else if (rzcVar2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                            ((dpd) arrayList6.get(i11)).set.archived = false;
                                        }
                                        ?? r8 = new int[arrayList6.size()];
                                        int i12 = 0;
                                        while (i12 < arrayListArr2[i7].size()) {
                                            dpd dpdVar4 = (dpd) arrayListArr2[i7].get(i12);
                                            int i13 = i9;
                                            while (true) {
                                                if (i13 < arrayList6.size()) {
                                                    i8 = i9;
                                                    dpdVar3 = dpdVar2;
                                                    z6 = z7;
                                                    if (dpdVar4.set.id == ((dpd) arrayList6.get(i13)).set.id) {
                                                        r8[i13] = i12;
                                                        arrayListArr2[i7].remove(i12);
                                                        e02.M.l(dpdVar4.set.id);
                                                        e02.N.l(dpdVar4.set.id);
                                                        e02.R.remove(dpdVar4.set.short_name);
                                                    } else {
                                                        i13++;
                                                        dpdVar2 = dpdVar3;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    z6 = z7;
                                                    i8 = i9;
                                                    dpdVar3 = dpdVar2;
                                                }
                                            }
                                            i12++;
                                            dpdVar2 = dpdVar3;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        int i14 = z7;
                                        boolean z8 = i9;
                                        dpd dpdVar5 = dpdVar2;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i15 = e02.c0[i7];
                                        long[] jArr = e02.b0;
                                        long t = cw6.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        ws7 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((dpd) arrayList6.get(i17)).set.id, i14);
                                        }
                                        f6b f6bVar = new f6b(context, dpdVar5, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        a41 a41Var = new a41(null, context, z8);
                                        a41Var.b = new fh6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        a41Var.c = new gu2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        f6bVar.setButton(a41Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.X.k(((dpd) arrayList6.get(i18)).set.id, new pt6(a41Var, (byte) 0));
                                        }
                                        c41.g(eVar2, f6bVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        dpd dpdVar6 = (dpd) arrayList6.get(i19);
                                        Context context2 = l04Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (dpdVar6 != null) {
                                            cw6.e0(zhf.w0).k2(context2, dpdVar6, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                l04Var3.A0(false);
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
                    textView2.setText(rf6.G(((dpd) arrayList2.get(0)).documents.size(), "RemoveManyEmojiCount", new Object[0]));
                } else {
                    textView2.setText(rf6.G(arrayList2.size(), "RemoveManyEmojiPacksCount", new Object[0]));
                }
                textView2.setOnClickListener(new View.OnClickListener(this) {
                    public final l04 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        boolean z4;
                        hp2 hp2Var;
                        boolean z5;
                        dpd dpdVar2;
                        int i7;
                        boolean z6;
                        int i8;
                        dpd dpdVar3;
                        boolean z7 = true;
                        int i9 = 0;
                        switch (r3) {
                            case 0:
                                ArrayList arrayList5 = arrayList2;
                                int size2 = arrayList5.size();
                                int[] iArr = new int[2];
                                int i10 = 0;
                                while (true) {
                                    int size3 = arrayList5.size();
                                    l04 l04Var2 = this.b;
                                    if (i10 < size3) {
                                        e eVar = l04Var2.l1;
                                        TLObject tLObject = (TLObject) arrayList5.get(i10);
                                        if (size2 == 1) {
                                            z4 = true;
                                        } else {
                                            z4 = false;
                                        }
                                        if (size2 > 1) {
                                            hp2Var = new hp2(l04Var2, iArr, size2, arrayList5, (byte) 1);
                                        } else {
                                            hp2Var = null;
                                        }
                                        l04.z0(eVar, tLObject, z4, hp2Var, null);
                                        i10++;
                                    } else {
                                        l04Var2.A0(true);
                                        if (size2 <= 1) {
                                            l04Var2.dismiss();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            default:
                                l04 l04Var3 = this.b;
                                l04Var3.dismiss();
                                e eVar2 = l04Var3.l1;
                                ArrayList arrayList6 = arrayList2;
                                if (eVar2 != null) {
                                    cw6 e02 = cw6.e0(eVar2.getCurrentAccount());
                                    Context context = eVar2.getContext();
                                    ArrayList[] arrayListArr2 = e02.K;
                                    if (!arrayList6.isEmpty() && (dpdVar2 = (dpd) c50.g(1, arrayList6)) != null) {
                                        rzc rzcVar2 = dpdVar2.set;
                                        if (rzcVar2.masks) {
                                            i7 = 1;
                                        } else if (rzcVar2.emojis) {
                                            i7 = 5;
                                        } else {
                                            i7 = 0;
                                        }
                                        for (int i11 = 0; i11 < arrayList6.size(); i11++) {
                                            ((dpd) arrayList6.get(i11)).set.archived = false;
                                        }
                                        ?? r8 = new int[arrayList6.size()];
                                        int i12 = 0;
                                        while (i12 < arrayListArr2[i7].size()) {
                                            dpd dpdVar4 = (dpd) arrayListArr2[i7].get(i12);
                                            int i13 = i9;
                                            while (true) {
                                                if (i13 < arrayList6.size()) {
                                                    i8 = i9;
                                                    dpdVar3 = dpdVar2;
                                                    z6 = z7;
                                                    if (dpdVar4.set.id == ((dpd) arrayList6.get(i13)).set.id) {
                                                        r8[i13] = i12;
                                                        arrayListArr2[i7].remove(i12);
                                                        e02.M.l(dpdVar4.set.id);
                                                        e02.N.l(dpdVar4.set.id);
                                                        e02.R.remove(dpdVar4.set.short_name);
                                                    } else {
                                                        i13++;
                                                        dpdVar2 = dpdVar3;
                                                        i9 = i8;
                                                        z7 = z6;
                                                    }
                                                } else {
                                                    z6 = z7;
                                                    i8 = i9;
                                                    dpdVar3 = dpdVar2;
                                                }
                                            }
                                            i12++;
                                            dpdVar2 = dpdVar3;
                                            i9 = i8;
                                            z7 = z6;
                                        }
                                        int i14 = z7;
                                        boolean z8 = i9;
                                        dpd dpdVar5 = dpdVar2;
                                        ArrayList arrayList7 = arrayListArr2[i7];
                                        int i15 = e02.c0[i7];
                                        long[] jArr = e02.b0;
                                        long t = cw6.t(arrayList7);
                                        jArr[i7] = t;
                                        int i16 = i7;
                                        e02.O1(i16, i15, t, arrayList7);
                                        ws7 notificationCenter = e02.getNotificationCenter();
                                        Object[] objArr = new Object[2];
                                        objArr[z8 ? 1 : 0] = Integer.valueOf(i16);
                                        objArr[i14] = Boolean.TRUE;
                                        notificationCenter.k(63, objArr);
                                        for (int i17 = z8 ? 1 : 0; i17 < arrayList6.size(); i17++) {
                                            e02.j1(((dpd) arrayList6.get(i17)).set.id, i14);
                                        }
                                        f6b f6bVar = new f6b(context, dpdVar5, arrayList6.size(), 0, null, eVar2.getResourceProvider());
                                        ?? r14 = new boolean[i14];
                                        a41 a41Var = new a41(null, context, z8);
                                        a41Var.b = new fh6(e02, r14, arrayList6, i16, r8, (byte) 1);
                                        a41Var.c = new gu2(e02, (boolean[]) r14, arrayList6, context, eVar2, i16);
                                        f6bVar.setButton(a41Var);
                                        for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                                            e02.X.k(((dpd) arrayList6.get(i18)).set.id, new pt6(a41Var, (byte) 0));
                                        }
                                        c41.g(eVar2, f6bVar, 2750).j();
                                    }
                                } else {
                                    for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                                        dpd dpdVar6 = (dpd) arrayList6.get(i19);
                                        Context context2 = l04Var3.getContext();
                                        if (i19 == 0) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (dpdVar6 != null) {
                                            cw6.e0(zhf.w0).k2(context2, dpdVar6, null, 0, null, null, true, z5, null, true);
                                        }
                                    }
                                }
                                l04Var3.A0(false);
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
        xp8Var.setVisibility(8);
        textView.setVisibility(8);
        textView2.setVisibility(8);
        F0(false);
    }

    public final void E0(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (pm.B(ave.u0(ave.b5, this.K0)) > 0.721f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (pm.B(ave.s(ave.u0(ave.m8, this.K0), 855638016)) > 0.721f) {
            z3 = true;
        }
        if (!z) {
            z2 = z3;
        }
        pm.q3(this, z2);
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
            i = pm.M(19.0f);
        }
        float f5 = i;
        boolean z3 = this.A1;
        mx mxVar = this.p1;
        FrameLayout frameLayout = this.s1;
        View view = this.r1;
        float f6 = 1.0f;
        float f7 = 0.0f;
        if (z2) {
            ViewPropertyAnimator animate = frameLayout.animate();
            if (z) {
                M2 = f5;
            } else {
                M2 = pm.M(16.0f);
            }
            ViewPropertyAnimator translationY = animate.translationY(M2);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            ViewPropertyAnimator duration = translationY.alpha(f3).setDuration(250L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).start();
            ViewPropertyAnimator animate2 = view.animate();
            if (z) {
                f4 = -(pm.M(68.0f) - f5);
            } else {
                f4 = 0.0f;
            }
            ViewPropertyAnimator translationY2 = animate2.translationY(f4);
            if (!z) {
                f6 = 0.0f;
            }
            translationY2.alpha(f6).setDuration(250L).setInterpolator(t43Var).start();
            ViewPropertyAnimator animate3 = mxVar.animate();
            if (!z3 && !z) {
                f7 = pm.M(68.0f) - f5;
            }
            animate3.translationY(f7).setDuration(250L).setInterpolator(t43Var).start();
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
                M = pm.M(16.0f);
            }
            frameLayout.setTranslationY(M);
            if (!z) {
                f6 = 0.0f;
            }
            view.setAlpha(f6);
            if (z) {
                f2 = -(pm.M(68.0f) - f5);
            } else {
                f2 = 0.0f;
            }
            view.setTranslationY(f2);
            if (!z3 && !z) {
                f7 = pm.M(68.0f) - f5;
            }
            mxVar.setTranslationY(f7);
        }
        this.I1 = z;
    }

    @Override
    public final int K() {
        int measuredHeight;
        int i = 0;
        mx mxVar = this.p1;
        if (mxVar == null) {
            measuredHeight = 0;
        } else {
            measuredHeight = mxVar.getMeasuredHeight();
        }
        int y0 = measuredHeight - y0();
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            i = viewGroup.getPaddingTop();
        }
        return pm.M(8.0f) + y0 + i + pm.n;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        h04 h04Var;
        dpd dpdVar;
        if (i == ws7.z0) {
            int i3 = 0;
            while (true) {
                mx mxVar = this.p1;
                if (i3 < mxVar.getChildCount()) {
                    View childAt = mxVar.getChildAt(i3);
                    if ((childAt instanceof h04) && (dpdVar = (h04Var = (h04) childAt).r) != null && dpdVar.set != null) {
                        h04Var.a(cw6.e0(this.a).E0(h04Var.r.set.id, true), true);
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
        e04 e04Var = this.o1;
        if (e04Var != null && e04Var.s) {
            e04Var.s = false;
            e04Var.invalidate();
        }
        super.dismiss();
        c04 c04Var = this.n1;
        if (c04Var != null) {
            ws7.f(c04Var.d).n(c04Var, ws7.D0);
        }
        ws7.e().k(ws7.m1, 4);
    }

    @Override
    public final void l0() {
        Boolean bool;
        try {
            super.l0();
            mi2 mi2Var = this.y1;
            if (mi2Var != null) {
                mi2Var.b(ave.u0(ave.xi, this.K0));
            }
            e04 e04Var = this.o1;
            if (e04Var != null && (bool = e04Var.c) != null) {
                E0(bool.booleanValue());
            }
            ViewGroup viewGroup = this.b;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.z0);
    }

    @Override
    public final void onBackPressed() {
        if (zw2.e().E) {
            zw2.e().c();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.z0);
    }

    @Override
    public final void show() {
        int currentAccount;
        rzc rzcVar;
        xr1 xr1Var;
        super.show();
        d04 d04Var = new d04(this);
        this.q1 = d04Var;
        this.p1.setAdapter(d04Var);
        ws7.e().k(ws7.l1, 4);
        c04 c04Var = this.n1;
        if (!c04Var.e) {
            c04Var.e = true;
            l04 l04Var = c04Var.f;
            int i = c04Var.d;
            c04Var.b = new ArrayList(c04Var.a.size());
            c04Var.c = new ArrayList[c04Var.a.size()];
            ws7.f(i).b(c04Var, 67);
            boolean[] zArr = new boolean[1];
            int i2 = 0;
            while (true) {
                if (i2 < c04Var.c.length) {
                    dpd n0 = cw6.e0(i).n0((q6c) c04Var.a.get(i2), null, false, false, new mw1(c04Var, zArr, (byte) 18));
                    if (c04Var.c.length == 1 && n0 != null && (rzcVar = n0.set) != null && !rzcVar.emojis) {
                        pm.h3(new i04(c04Var, (byte) 0));
                        Context context = l04Var.getContext();
                        e eVar = l04Var.l1;
                        q6c q6cVar = (q6c) c04Var.a.get(i2);
                        e eVar2 = l04Var.l1;
                        if (eVar2 instanceof wu1) {
                            xr1Var = ((wu1) eVar2).e0;
                        } else {
                            xr1Var = null;
                        }
                        new l7b(context, eVar, q6cVar, null, xr1Var, l04Var.K0).show();
                    } else {
                        c04Var.b.add(n0);
                        c04Var.a(i2, n0);
                        i2++;
                    }
                } else {
                    l04 l04Var2 = c04Var.h;
                    l04Var2.D0();
                    mx mxVar = l04Var2.p1;
                    if (mxVar != null && mxVar.getAdapter() != null) {
                        mxVar.getAdapter().f();
                    }
                }
            }
        }
        D0();
        e eVar3 = this.l1;
        if (eVar3 == null) {
            currentAccount = zhf.w0;
        } else {
            currentAccount = eVar3.getCurrentAccount();
        }
        cw6.e0(currentAccount).E(5);
    }

    public final int y0() {
        if (this.b == null) {
            return 0;
        }
        mx mxVar = this.p1;
        if (mxVar != null && mxVar.getChildCount() >= 1) {
            View childAt = mxVar.getChildAt(0);
            b72 b72Var = this.m1;
            if (childAt != b72Var) {
                return this.b.getPaddingTop();
            }
            return b72Var.getBottom() + ((int) mxVar.getY());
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
