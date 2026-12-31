package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Collection;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d25 extends sz0 implements ss7 {
    public final ArrayList A2;
    public boolean B2;
    public int C2;
    public s35 D2;
    public boolean E2;
    public final int R1;
    public kgf S1;
    public List T1;
    public ivb U1;
    public final long V1;
    public final boolean W1;
    public final String X1;
    public final c6 Y1;
    public final FrameLayout Z1;
    public final LinearLayout a2;
    public final h94 b2;
    public final q15 c2;
    public final kk d2;
    public final kk e2;
    public final ArrayList f2;
    public final c0b g2;
    public int h2;
    public int i2;
    public int j2;
    public int k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public t1b p2;
    public final aa6 q2;
    public final TextView r2;
    public final TextView s2;
    public boolean t2;
    public final poa u2;
    public final zn0 v2;
    public final View w2;
    public final View x2;
    public final o2a y2;
    public final trf z2;

    public d25(final android.content.Context r34, final int r35, final long r36, java.util.List r38, final defpackage.yjf r39) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d25.<init>(android.content.Context, int, long, java.util.List, yjf):void");
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(this.m1, getContext(), this.R1, 0, true, new tw4(this, (byte) 3), this.K0);
        this.S1 = kgfVar;
        kgfVar.r = false;
        return kgfVar;
    }

    @Override
    public final CharSequence E0() {
        if (this.W1) {
            return rf6.M0(2131749805, null);
        }
        return wx3.m(rf6.a0(null, null, 2131749714, this.X1), null, false, null, 0);
    }

    @Override
    public final void I0(android.graphics.Canvas r12, int r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d25.I0(android.graphics.Canvas, int):void");
    }

    @Override
    public final void S0() {
        super.S0();
        poa poaVar = this.u2;
        if (poaVar != null) {
            poaVar.setTitle(E0());
        }
    }

    public final void U0(ArrayList arrayList, kgf kgfVar) {
        boolean z;
        ArrayList arrayList2;
        boolean z2;
        boolean z3;
        float f;
        float f2;
        float f3;
        long j;
        float f4;
        c0b c0bVar;
        fwc fwcVar;
        boolean z4;
        boolean z5;
        ivb ivbVar;
        boolean z6;
        boolean z7;
        ivb ivbVar2;
        trf trfVar;
        ivb ivbVar3;
        c0b c0bVar2;
        c0b c0bVar3;
        ivb ivbVar4;
        this.B2 = false;
        this.t2 = false;
        if (!this.W1 && this.V1 >= 0 && ((ivbVar4 = this.U1) == null || !ivbVar4.disallow_premium_gifts)) {
            arrayList.add(aff.k(this.Y1));
            this.t2 = true;
            arrayList.add(aff.k(this.Z1));
            ArrayList arrayList3 = this.f2;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ArrayList arrayList4 = this.f2;
                int size = arrayList4.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList4.get(i);
                    i++;
                    int i2 = w15.b;
                    aff M = aff.M(w15.class);
                    M.v = 1;
                    M.H = (y05) obj;
                    arrayList.add(M);
                }
            } else {
                aff q = aff.q(1, 34);
                q.v = 1;
                arrayList.add(q);
                aff q2 = aff.q(2, 34);
                q2.v = 1;
                arrayList.add(q2);
                aff q3 = aff.q(3, 34);
                q3.v = 1;
                arrayList.add(q3);
            }
            z = true;
        } else {
            z = false;
        }
        l0b v = l0b.v(this.R1, false);
        if (this.l2) {
            arrayList2 = v.J;
        } else {
            arrayList2 = v.I;
        }
        if (this.U1 != null) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new rm1(this, (byte) 3)).collect(Collectors.toCollection(new sm1((byte) 0)));
        }
        if (this.V1 < 0) {
            arrayList2 = (ArrayList) Collection.EL.stream(arrayList2).filter(new rf((byte) 5)).collect(Collectors.toCollection(new sm1((byte) 0)));
        }
        if (this.V1 != zhf.h(this.R1).e() && (c0bVar3 = this.g2) != null) {
            ArrayList arrayList5 = c0bVar3.l;
            int size2 = arrayList5.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList5.get(i3);
                i3++;
                fwc fwcVar2 = ((etc) obj2).gift;
                if ((fwcVar2 instanceof nxc) && !mz7.p(fwcVar2)) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        float f5 = 300.0f;
        if (!gg7.w1(this.R1).r4.P2.f && (!arrayList2.isEmpty() || ((ivbVar3 = this.U1) != null && !ivbVar3.disallow_unique_stargifts && (c0bVar2 = this.g2) != null && !c0bVar2.l.isEmpty()))) {
            if (!z) {
                arrayList.add(aff.k(this.Y1));
            } else {
                arrayList.add(aff.F(pm.M(16.0f)));
            }
            arrayList.add(aff.k(this.a2));
            TreeSet treeSet = new TreeSet();
            ivb ivbVar5 = this.U1;
            if (ivbVar5 == null || !ivbVar5.disallow_unique_stargifts) {
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    treeSet.add(Long.valueOf(((fwc) arrayList2.get(i4)).stars));
                }
            }
            ArrayList arrayList6 = new ArrayList();
            this.i2 = -1;
            this.h2 = -1;
            if (!arrayList2.isEmpty()) {
                this.h2 = arrayList6.size();
                arrayList6.add(rf6.M0(2131749816, null));
            }
            ivb ivbVar6 = this.U1;
            if ((ivbVar6 == null || !ivbVar6.disallow_unique_stargifts) && z2) {
                this.i2 = arrayList6.size();
                arrayList6.add(rf6.M0(2131749812, null));
            }
            this.j2 = arrayList6.size();
            arrayList6.add(rf6.M0(2131749815, null));
            if ((this.m2 || this.o2) && !this.n2) {
                this.k2 = this.j2;
            }
            arrayList.add(aff.n(this.x2, 52));
            this.B2 = true;
            ArrayList arrayList7 = this.A2;
            float f6 = 1.0f;
            if (this.z2 != null) {
                if (!arrayList7.equals(arrayList6)) {
                    arrayList7.clear();
                    arrayList7.addAll(arrayList6);
                    this.z2.d();
                    int i5 = 0;
                    while (true) {
                        int size3 = arrayList6.size();
                        trfVar = this.z2;
                        if (i5 >= size3) {
                            break;
                        }
                        trfVar.a(i5, (CharSequence) arrayList6.get(i5));
                        i5++;
                    }
                    trfVar.b();
                    this.y2.requestLayout();
                }
                int currentTabId = this.z2.getCurrentTabId();
                int i6 = this.k2;
                if (currentTabId != i6) {
                    this.z2.h(1.0f, i6);
                }
            }
            if (this.k2 == this.j2 && !this.W1 && this.V1 >= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 == this.E2) {
                j = 0;
            } else {
                this.E2 = z3;
                ViewPropertyAnimator animate = this.d2.animate();
                float f7 = 0.0f;
                if (!z3) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f);
                if (!z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.85f;
                }
                ViewPropertyAnimator scaleX = alpha.scaleX(f2);
                if (!z3) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.85f;
                }
                j = 0;
                ViewPropertyAnimator duration = scaleX.scaleY(f3).setDuration(380L);
                t43 t43Var = t43.h;
                duration.setInterpolator(t43Var).start();
                ViewPropertyAnimator animate2 = this.e2.animate();
                if (z3) {
                    f7 = 1.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f7);
                if (z3) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.85f;
                }
                ViewPropertyAnimator scaleX2 = alpha2.scaleX(f4);
                if (!z3) {
                    f6 = 0.85f;
                }
                scaleX2.scaleY(f6).setDuration(380L).setInterpolator(t43Var).start();
            }
            if (this.g2 != null && this.k2 == this.i2) {
                arrayList2 = new ArrayList();
                ArrayList arrayList8 = this.g2.l;
                int size4 = arrayList8.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj3 = arrayList8.get(i7);
                    i7++;
                    etc etcVar = (etc) obj3;
                    fwc fwcVar3 = etcVar.gift;
                    if ((fwcVar3 instanceof nxc) && !mz7.p(fwcVar3)) {
                        arrayList2.add(etcVar.gift);
                    }
                }
            }
            int i8 = 0;
            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                fwc fwcVar4 = (fwc) arrayList2.get(i9);
                int i10 = this.k2;
                if (i10 == this.h2 || i10 == this.i2 || (i10 == this.j2 && (fwcVar4.availability_resale > j || fwcVar4.require_premium || fwcVar4.locked_until_date != 0))) {
                    if (!fwcVar4.sold_out && fwcVar4.availability_resale > j && i10 != this.j2) {
                        if (i10 == this.i2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (fwcVar4.limited && (ivbVar2 = this.U1) != null && ivbVar2.disallow_limited_stargifts) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        aff i11 = w15.i(i10, fwcVar4, z6, z7, false, false, false);
                        fwcVar = fwcVar4;
                        arrayList.add(i11);
                        i8++;
                    } else {
                        fwcVar = fwcVar4;
                    }
                    int i12 = this.k2;
                    if (i12 == this.i2) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (fwcVar.limited && (ivbVar = this.U1) != null && ivbVar.disallow_limited_stargifts) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    arrayList.add(w15.i(i12, fwcVar, z4, z5, true, false, false));
                    i8++;
                }
            }
            int i13 = this.k2;
            int i14 = this.i2;
            if (i13 == i14 && (c0bVar = this.g2) != null && !c0bVar.j) {
                c0bVar.a();
                aff q4 = aff.q(4, 34);
                q4.v = 1;
                arrayList.add(q4);
                aff q5 = aff.q(5, 34);
                q5.v = 1;
                arrayList.add(q5);
                aff q6 = aff.q(6, 34);
                q6.v = 1;
                arrayList.add(q6);
            } else if (i13 != i14 && v.C) {
                aff q7 = aff.q(4, 34);
                q7.v = 1;
                arrayList.add(q7);
                aff q8 = aff.q(5, 34);
                q8.v = 1;
                arrayList.add(q8);
                aff q9 = aff.q(6, 34);
                q9.v = 1;
                arrayList.add(q9);
            }
            if (i8 >= 9) {
                f5 = 40.0f;
            }
            arrayList.add(aff.F(pm.M(f5)));
            return;
        }
        ivb ivbVar7 = this.U1;
        if (ivbVar7 != null && !ivbVar7.disallow_unique_stargifts && arrayList2.isEmpty()) {
            arrayList.add(aff.F(pm.M(300.0f)));
        }
    }

    public final float V0() {
        int i = 0;
        float f = Float.MAX_VALUE;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i < rb9Var.getChildCount()) {
                View childAt = rb9Var.getChildAt(i);
                int U = RecyclerView.U(childAt);
                if (U == 1) {
                    return rb9Var.getY() + childAt.getY();
                }
                if (U > 1) {
                    f = -3.4028235E38f;
                }
                i++;
            } else if (f == Float.MAX_VALUE) {
                return rb9Var.getHeight();
            } else {
                return f;
            }
        }
    }

    public final void W0(boolean z) {
        this.l2 = z;
        this.S1.O(false);
    }

    public final void X0() {
        List list;
        qpc qpcVar;
        ArrayList arrayList = this.f2;
        arrayList.clear();
        if (arrayList.isEmpty() && (list = this.T1) != null && !list.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            long j = 0;
            for (int size = this.T1.size() - 1; size >= 0; size--) {
                qpc qpcVar2 = (qpc) this.T1.get(size);
                if (!"XTR".equalsIgnoreCase(qpcVar2.currency)) {
                    Iterator it = this.T1.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            qpcVar = (qpc) it.next();
                            if (qpcVar != qpcVar2 && "XTR".equalsIgnoreCase(qpcVar.currency) && qpcVar.months == qpcVar2.months) {
                                break;
                            }
                        } else {
                            qpcVar = null;
                            break;
                        }
                    }
                    y05 y05Var = new y05(qpcVar2, qpcVar);
                    arrayList.add(y05Var);
                    if (n21.b()) {
                        if (y05Var.f() > j) {
                            j = y05Var.f();
                        }
                    } else if (y05Var.h() != null && wj0.h().j()) {
                        ?? obj = new Object();
                        obj.b = "inapp";
                        obj.a = y05Var.h();
                        arrayList2.add(obj.a());
                    }
                }
            }
            if (n21.b()) {
                int size2 = arrayList.size();
                int i = 0;
                while (i < size2) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((y05) obj2).f = j;
                }
            } else if (!arrayList2.isEmpty()) {
                System.currentTimeMillis();
                wj0.h().o(arrayList2, new j15(this));
            }
        }
        if (arrayList.isEmpty()) {
            fp0.l(this.R1, null, new ol3(this, (byte) 12));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kgf kgfVar;
        ivb ivbVar;
        if (i == ws7.s5) {
            X0();
        } else if (i == ws7.L3) {
            kgf kgfVar2 = this.S1;
            if (kgfVar2 != null) {
                kgfVar2.O(true);
            }
        } else if (i == ws7.G0) {
            if (!this.L) {
                long longValue = ((Long) objArr[0]).longValue();
                long j = this.V1;
                if (longValue == j && j > 0) {
                    int i3 = this.R1;
                    t8d c2 = gg7.w1(i3).c2(j);
                    if (j != zhf.h(i3).e() && c2 != null) {
                        ivbVar = c2.disallowed_stargifts;
                    } else {
                        ivbVar = null;
                    }
                    this.U1 = ivbVar;
                    if (ivbVar != null && ivbVar.disallow_premium_gifts && ivbVar.disallow_unique_stargifts && ivbVar.disallow_limited_stargifts && ivbVar.disallow_unlimited_stargifts) {
                        dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            c50.w(rf6.a0(null, null, 2131743155, nth.s(j)), j41.b0(T), 2131624012, 36);
                            return;
                        }
                        return;
                    }
                    kgf kgfVar3 = this.S1;
                    if (kgfVar3 != null) {
                        kgfVar3.O(true);
                    }
                }
                ArrayList arrayList = this.f2;
                if (arrayList == null || arrayList.isEmpty()) {
                    X0();
                    kgf kgfVar4 = this.S1;
                    if (kgfVar4 != null) {
                        kgfVar4.O(true);
                    }
                }
            }
        } else if (i == ws7.O3) {
            if (!this.L) {
                fwc fwcVar = (fwc) objArr[0];
                new j41(this.c, this.K0).s(fwcVar.sticker, rf6.M0(2131749833, null), pm.X2(rf6.H(',', "Gift2SoldOutCount", fwcVar.availability_total))).j();
                kgf kgfVar5 = this.S1;
                if (kgfVar5 != null) {
                    kgfVar5.O(true);
                }
            }
        } else if (i == ws7.M3 && objArr[1] == this.g2 && (kgfVar = this.S1) != null) {
            kgfVar.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        int i = this.R1;
        ws7.f(i).n(this, ws7.s5);
        ws7.f(i).n(this, ws7.L3);
        ws7.f(i).n(this, ws7.G0);
        ws7.f(i).n(this, ws7.O3);
        ws7.f(i).n(this, ws7.M3);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void show() {
        int i = this.R1;
        if (gg7.w1(i).B2()) {
            rzg.b(i);
            return;
        }
        ivb ivbVar = this.U1;
        if (ivbVar != null && ivbVar.disallow_premium_gifts && ivbVar.disallow_unique_stargifts && ivbVar.disallow_limited_stargifts && ivbVar.disallow_unlimited_stargifts) {
            e T = LaunchActivity.T();
            if (T != null) {
                c50.w(rf6.a0(null, null, 2131743155, nth.s(this.V1)), j41.b0(T), 2131624012, 36);
                return;
            }
            return;
        }
        super.show();
    }

    public d25(LaunchActivity launchActivity, int i, long j) {
        this(launchActivity, i, j, null, null);
    }
}
