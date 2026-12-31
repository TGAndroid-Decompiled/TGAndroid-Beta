package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class fp2 extends sy0 implements ss7, ka4, dh3 {
    public static final int O1 = 0;
    public final wb A1;
    public final wb B1;
    public final f65 C1;
    public final f65 D1;
    public final View E1;
    public final np2 F1;
    public final boolean G1;
    public final p71 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public ut5 M1;
    public ut5 N1;
    public final zn0 k1;
    public final zn0 l1;
    public final tr1 m1;
    public final long n1;
    public iqb o1;
    public boolean p1;
    public k61 q1;
    public k61 r1;
    public final e s1;
    public final ap2 t1;
    public final zo2 u1;
    public final zo2 v1;
    public final vs4 w1;
    public final vs4 x1;
    public final hj4 y1;
    public final pgf z1;

    public fp2(e eVar, long j, ArrayList arrayList, p71 p71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        t43 t43Var = t43.h;
        this.k1 = new zn0(1, this, t43Var, 350L, false);
        this.l1 = new zn0(2, this, t43Var, 350L, false);
        this.C1 = new f65(2);
        this.D1 = new f65(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        ut5 ut5Var = ut5.e;
        this.M1 = ut5Var;
        this.N1 = ut5Var;
        pm.T(getWindow());
        this.s1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.G1 = z;
        this.J1 = arrayList;
        this.H1 = p71Var;
        Context context = eVar.getContext();
        ws7.f(this.a).b(this, ws7.V);
        ws7.f(this.a).b(this, 2);
        int i = ave.U6;
        paint.setColor(ave.u0(i, this.K0));
        F(i);
        this.b = new bp2(this, context);
        tr1 tr1Var = new tr1((byte) 1, context, this);
        this.m1 = tr1Var;
        int i2 = this.v0;
        tr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, g2i.e(-1, -1, 119));
        this.A1 = new wb((byte) 10, context, this);
        this.B1 = new wb((byte) 10, context, this);
        vs4 vs4Var = new vs4(context, this.K0);
        this.w1 = vs4Var;
        vs4Var.setCloseButtonVisible(true);
        vs4Var.y = true;
        vs4Var.updateColors();
        String M0 = rf6.M0(2131745365, null);
        n7 n7Var = vs4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new yo2(this, (byte) 0));
        vs4Var.setVisibility(8);
        vs4 vs4Var2 = new vs4(context, this.K0);
        this.x1 = vs4Var2;
        vs4Var2.setCloseButtonVisible(true);
        vs4Var2.y = true;
        vs4Var2.updateColors();
        String M02 = rf6.M0(2131745365, null);
        n7 n7Var2 = vs4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new yo2(this, (byte) 1));
        vs4Var2.setVisibility(8);
        pgf pgfVar = new pgf(context, this.a, 0, false, new uo2(this, (byte) 0), new vo2(this, (byte) 0), null, this.K0);
        this.z1 = pgfVar;
        pgfVar.l(new qo2(this, (byte) 1));
        pgfVar.setClipToPadding(false);
        pgfVar.setVisibility(8);
        pgfVar.z1();
        pgfVar.j3.r = false;
        pgfVar.setPadding(0, pm.M(52.0f) + pm.m, 0, pm.n);
        hj4 hj4Var = new hj4(eVar);
        this.y1 = hj4Var;
        hj4Var.setVisibility(8);
        hj4Var.setBackground(null);
        hj4Var.setChatPreviewDelegate(new fk7((byte) 16));
        hj4Var.setUiCallback(new tq9(this, (byte) 24));
        hj4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        wue wueVar = this.K0;
        np2 np2Var = new np2(context2, wueVar, new j41((FrameLayout) this.b, wueVar), this.a, j);
        this.F1 = np2Var;
        np2Var.h = new uh2(this, eVar, (byte) 21);
        this.n1 = j;
        this.o1 = gg7.w1(this.a).O0(Long.valueOf(j));
        gg7.w1(this.a).P0(j);
        iqb iqbVar = this.o1;
        if (iqbVar != null && iqbVar.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p1 = z2;
        yj4 yj4Var = new yj4(2131232721, 4, nth.t(iqbVar));
        yj4Var.f = this.o1;
        yj4Var.h = false;
        ArrayList arrayList2 = vs4Var.K;
        arrayList2.add(yj4Var);
        vs4Var.N = arrayList2.size() - 1;
        vs4Var.f();
        o0(ave.u0(i, this.K0));
        this.u1 = new zo2(this, context, (byte) 1);
        this.t1 = new ap2(this, context);
        this.v1 = new zo2(this, context, (byte) 0);
        this.m1.setAdapter(new vm2(this, (byte) 1));
        vs4Var.setCloseButtonOnClickListener(new wo2(this, (byte) 0));
        vs4Var2.setCloseButtonOnClickListener(new wo2(this, (byte) 1));
        np2Var.d();
        gg7.w1(this.a).h3(0, j, true);
        c41.a((FrameLayout) this.b, new k00((byte) 6));
        ViewGroup viewGroup = this.b;
        vo2 vo2Var = new vo2(this, (byte) 1);
        WeakHashMap weakHashMap = fqf.a;
        xpf.i(viewGroup, vo2Var);
    }

    public final void A0(iqb iqbVar, long j, boolean z) {
        long j2 = -iqbVar.id;
        boolean V = gd2.V(iqbVar);
        if (!gd2.T(iqbVar)) {
            bf bfVar = new bf(3, null, getContext());
            bfVar.r(250L);
            gg7.w1(this.a).R(getContext(), -j2, null, new xn2(this, bfVar, j, z, (byte) 1), null);
            return;
        }
        gg7.w1(this.a).b3(j2, j, false, z, new xo2(this, V, (byte) 0));
    }

    public final void B0(aff affVar) {
        Object obj = affVar.H;
        if (obj instanceof iqb) {
            iqb iqbVar = (iqb) obj;
            if (this.G1) {
                this.H1.a(iqbVar);
                dismiss();
                return;
            }
            new sn2(getContext(), this.o1, -iqbVar.id, new mw1(this, iqbVar, (byte) 11)).show();
        }
    }

    @Override
    public final void C() {
        ws7.f(this.a).n(this, ws7.V);
        ws7.f(this.a).n(this, 2);
        super.C();
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 8;
        if (i == 1) {
            float a = qwh.a(f);
            float V1 = pm.V1(0.9f, 1.0f, a);
            ap2 ap2Var = this.t1;
            ap2Var.a.setAlpha(a);
            ap2Var.a.setScaleX(V1);
            ap2Var.a.setScaleY(V1);
            a aVar = ap2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float V12 = pm.V1(0.9f, 1.0f, f);
            vs4 vs4Var = this.w1;
            vs4Var.setAlpha(f);
            vs4Var.setScaleX(V12);
            vs4Var.setScaleY(V12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            vs4Var.setVisibility(i7);
            ap2Var.d.setAlpha(a);
            pgf pgfVar = ap2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            pgfVar.setVisibility(i8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(pm.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(pm.V1(0.95f, 1.0f, a));
            k61 k61Var = this.q1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            k61Var.setVisibility(i9);
            hj4 hj4Var = this.y1;
            hj4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            hj4Var.setVisibility(i10);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = qwh.a(f);
            float V13 = pm.V1(0.9f, 1.0f, a2);
            zo2 zo2Var = this.v1;
            zo2Var.a.setAlpha(a2);
            zo2Var.a.setScaleX(V13);
            zo2Var.a.setScaleY(V13);
            a aVar2 = zo2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float V14 = pm.V1(0.9f, 1.0f, f);
            vs4 vs4Var2 = this.x1;
            vs4Var2.setAlpha(f);
            vs4Var2.setScaleX(V14);
            vs4Var2.setScaleY(V14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            vs4Var2.setVisibility(i3);
            zo2Var.d.setAlpha(a2);
            pgf pgfVar2 = zo2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            pgfVar2.setVisibility(i4);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(pm.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(pm.V1(0.95f, 1.0f, a2));
                k61 k61Var2 = this.r1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                k61Var2.setVisibility(i5);
            }
            pgf pgfVar3 = this.z1;
            pgfVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            pgfVar3.setVisibility(i11);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.V;
        long j = this.n1;
        ap2 ap2Var = this.t1;
        if (i == i3) {
            if (((lqb) objArr[0]).id == j) {
                ap2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = gg7.A5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                iqb O0 = gg7.w1(this.a).O0(Long.valueOf(j));
                this.o1 = O0;
                ap2Var.a.setTitle(nth.l(O0));
                ap2Var.h.g(this.o1, ap2Var.n);
            }
        }
    }

    @Override
    public final void k(hh3 hh3Var) {
        if (gg7.w1(this.a).S1().J(hh3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), hh3Var.getDialogId(), b9b.a((rb9) hh3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void l0() {
        Paint paint = this.I1;
        try {
            super.l0();
            int u0 = ave.u0(ave.U6, this.K0);
            if (paint.getColor() != u0) {
                o0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void o(hh3 hh3Var) {
        fyb g;
        if (hh3Var.getMessage() != null && (g = gg7.w1(this.a).m4.g(-hh3Var.getDialogId(), z77.j2(this.a, hh3Var.getMessage().k, true, false))) != null) {
            xq4.m(this.s1, -hh3Var.getDialogId(), g, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        tr1 tr1Var = this.m1;
        if (tr1Var.getCurrentPosition() > 0) {
            if (tr1Var.getCurrentPosition() == 2) {
                zn0 zn0Var = this.l1;
                if (zn0Var.f) {
                    this.v1.d.i3.g1(1, this.N1.b);
                    zn0Var.a(false, true);
                    this.s0 = true;
                    vs4 vs4Var = this.x1;
                    pm.x1(vs4Var.r);
                    vs4Var.r.clearFocus();
                    return;
                }
            }
            tr1Var.C(0);
            return;
        }
        super.onBackPressed();
    }

    public final boolean y0(aff affVar) {
        Object obj = affVar.H;
        if (obj instanceof lo2) {
            lo2 lo2Var = (lo2) obj;
            long j = lo2Var.a;
            iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-j));
            s8d b2 = gg7.w1(this.a).b2(Long.valueOf(j));
            e eVar = this.s1;
            if (b2 != null) {
                eVar.presentFragment(wu1.ra(b2.id));
                return true;
            } else if (!gd2.t0(O0) && !gd2.j0(O0)) {
                new ho2(getContext(), O0, new sa2(this, lo2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(wu1.ra(-O0.id));
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean z() {
        if (!this.k1.f && !this.l1.f) {
            View currentView = this.m1.getCurrentView();
            if (currentView instanceof dp2) {
                return ((dp2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final void z0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(aff.G(99, (int) (pm.q.y * 0.35f)));
            arrayList.add(aff.G(0, pm.M(56.0f)));
        }
        if (this.J1 != null) {
            if (z && (str2 = this.L1) != null) {
                str = str2.toLowerCase();
            } else {
                str = null;
            }
            ArrayList arrayList2 = this.J1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                iqb iqbVar = (iqb) obj;
                if (z && !TextUtils.isEmpty(str)) {
                    String str3 = iqbVar.title;
                    if (str3 != null && str3.toLowerCase().contains(str)) {
                        arrayList.add(aff.x(iqbVar));
                    }
                } else {
                    arrayList.add(aff.x(iqbVar));
                }
            }
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(hh3 hh3Var) {
    }

    @Override
    public final void v(hh3 hh3Var) {
    }

    @Override
    public final void G0(float f, int i) {
    }

    public fp2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
