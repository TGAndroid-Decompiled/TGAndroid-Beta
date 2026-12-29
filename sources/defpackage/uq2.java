package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class uq2 extends dz0 implements ax7, lc4, ui3 {
    public static final int O1 = 0;
    public final ub A1;
    public final ub B1;
    public final a95 C1;
    public final a95 D1;
    public final View E1;
    public final cr2 F1;
    public final boolean G1;
    public final b81 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public ex5 M1;
    public ex5 N1;
    public final fo0 k1;
    public final fo0 l1;
    public final os1 m1;
    public final long n1;
    public bxb o1;
    public boolean p1;
    public w61 q1;
    public w61 r1;
    public final e s1;
    public final pq2 t1;
    public final oq2 u1;
    public final oq2 v1;
    public final jv4 w1;
    public final jv4 x1;
    public final vl4 y1;
    public final l8f z1;

    public uq2(e eVar, long j, ArrayList arrayList, b81 b81Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        i63 i63Var = i63.h;
        this.k1 = new fo0(1, this, i63Var, 350L, false);
        this.l1 = new fo0(2, this, i63Var, 350L, false);
        this.C1 = new a95(2);
        this.D1 = new a95(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        ex5 ex5Var = ex5.e;
        this.M1 = ex5Var;
        this.N1 = ex5Var;
        nm.T(getWindow());
        this.s1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.G1 = z;
        this.J1 = arrayList;
        this.H1 = b81Var;
        Context context = eVar.getContext();
        ex7.f(this.a).b(this, ex7.V);
        ex7.f(this.a).b(this, 2);
        int i = yle.U6;
        paint.setColor(yle.u0(i, this.K0));
        F(i);
        this.b = new qq2(this, context);
        os1 os1Var = new os1((byte) 1, context, this);
        this.m1 = os1Var;
        int i2 = this.v0;
        os1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, euh.e(-1, -1, 119));
        this.A1 = new ub((byte) 9, context, this);
        this.B1 = new ub((byte) 9, context, this);
        jv4 jv4Var = new jv4(context, this.K0);
        this.w1 = jv4Var;
        jv4Var.setCloseButtonVisible(true);
        jv4Var.y = true;
        jv4Var.updateColors();
        String M0 = fj6.M0(2131745365, null);
        l7 l7Var = jv4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new nq2(this, (byte) 0));
        jv4Var.setVisibility(8);
        jv4 jv4Var2 = new jv4(context, this.K0);
        this.x1 = jv4Var2;
        jv4Var2.setCloseButtonVisible(true);
        jv4Var2.y = true;
        jv4Var2.updateColors();
        String M02 = fj6.M0(2131745365, null);
        l7 l7Var2 = jv4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new nq2(this, (byte) 1));
        jv4Var2.setVisibility(8);
        l8f l8fVar = new l8f(context, this.a, 0, false, new jq2(this, (byte) 0), new kq2(this, (byte) 0), null, this.K0);
        this.z1 = l8fVar;
        l8fVar.l(new fq2(this, (byte) 1));
        l8fVar.setClipToPadding(false);
        l8fVar.setVisibility(8);
        l8fVar.z1();
        l8fVar.j3.r = false;
        l8fVar.setPadding(0, nm.M(52.0f) + nm.m, 0, nm.n);
        vl4 vl4Var = new vl4(eVar);
        this.y1 = vl4Var;
        vl4Var.setVisibility(8);
        vl4Var.setBackground(null);
        vl4Var.setChatPreviewDelegate(new Object());
        vl4Var.setUiCallback(new j75(this, (byte) 25));
        vl4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        ule uleVar = this.K0;
        cr2 cr2Var = new cr2(context2, uleVar, new v41((FrameLayout) this.b, uleVar), this.a, j);
        this.F1 = cr2Var;
        cr2Var.h = new c57(this, eVar, false, (byte) 18);
        this.n1 = j;
        this.o1 = mk7.w1(this.a).O0(Long.valueOf(j));
        mk7.w1(this.a).P0(j);
        bxb bxbVar = this.o1;
        if (bxbVar != null && bxbVar.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p1 = z2;
        lm4 lm4Var = new lm4(2131232721, 4, gj3.t(bxbVar));
        lm4Var.f = this.o1;
        lm4Var.h = false;
        ArrayList arrayList2 = jv4Var.K;
        arrayList2.add(lm4Var);
        jv4Var.N = arrayList2.size() - 1;
        jv4Var.f();
        p0(yle.u0(i, this.K0));
        this.u1 = new oq2(this, context, (byte) 1);
        this.t1 = new pq2(this, context);
        this.v1 = new oq2(this, context, (byte) 0);
        this.m1.setAdapter(new jo2(this, (byte) 1));
        jv4Var.setCloseButtonOnClickListener(new lq2(this, (byte) 0));
        jv4Var2.setCloseButtonOnClickListener(new lq2(this, (byte) 1));
        cr2Var.d();
        mk7.w1(this.a).h3(0, j, true);
        o41.a((FrameLayout) this.b, new o00((byte) 6));
        ViewGroup viewGroup = this.b;
        kq2 kq2Var = new kq2(this, (byte) 1);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(viewGroup, kq2Var);
    }

    public final void A0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(v6f.G(99, (int) (nm.q.y * 0.35f)));
            arrayList.add(v6f.G(0, nm.M(56.0f)));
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
                bxb bxbVar = (bxb) obj;
                if (z && !TextUtils.isEmpty(str)) {
                    String str3 = bxbVar.title;
                    if (str3 != null && str3.toLowerCase().contains(str)) {
                        arrayList.add(v6f.x(bxbVar));
                    }
                } else {
                    arrayList.add(v6f.x(bxbVar));
                }
            }
        }
    }

    public final void B0(bxb bxbVar, long j, boolean z) {
        long j2 = -bxbVar.id;
        boolean V = qe2.V(bxbVar);
        if (!qe2.T(bxbVar)) {
            ze zeVar = new ze(3, null, getContext());
            zeVar.r(250L);
            mk7.w1(this.a).R(getContext(), -j2, null, new lp2(this, zeVar, j, z, (byte) 1), null);
            return;
        }
        mk7.w1(this.a).b3(j2, j, false, z, new mq2(this, V, (byte) 0));
    }

    @Override
    public final void C() {
        ex7.f(this.a).n(this, ex7.V);
        ex7.f(this.a).n(this, 2);
        super.C();
    }

    public final void C0(v6f v6fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof bxb) {
            bxb bxbVar = (bxb) obj;
            if (this.G1) {
                this.H1.a(bxbVar);
                dismiss();
                return;
            }
            new gp2(getContext(), this.o1, -bxbVar.id, new ox1(this, bxbVar, (byte) 11)).show();
        }
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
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
            float a = joh.a(f);
            float V1 = nm.V1(0.9f, 1.0f, a);
            pq2 pq2Var = this.t1;
            pq2Var.a.setAlpha(a);
            pq2Var.a.setScaleX(V1);
            pq2Var.a.setScaleY(V1);
            a aVar = pq2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float V12 = nm.V1(0.9f, 1.0f, f);
            jv4 jv4Var = this.w1;
            jv4Var.setAlpha(f);
            jv4Var.setScaleX(V12);
            jv4Var.setScaleY(V12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            jv4Var.setVisibility(i7);
            pq2Var.d.setAlpha(a);
            l8f l8fVar = pq2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            l8fVar.setVisibility(i8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(nm.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(nm.V1(0.95f, 1.0f, a));
            w61 w61Var = this.q1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            w61Var.setVisibility(i9);
            vl4 vl4Var = this.y1;
            vl4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            vl4Var.setVisibility(i10);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = joh.a(f);
            float V13 = nm.V1(0.9f, 1.0f, a2);
            oq2 oq2Var = this.v1;
            oq2Var.a.setAlpha(a2);
            oq2Var.a.setScaleX(V13);
            oq2Var.a.setScaleY(V13);
            a aVar2 = oq2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float V14 = nm.V1(0.9f, 1.0f, f);
            jv4 jv4Var2 = this.x1;
            jv4Var2.setAlpha(f);
            jv4Var2.setScaleX(V14);
            jv4Var2.setScaleY(V14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            jv4Var2.setVisibility(i3);
            oq2Var.d.setAlpha(a2);
            l8f l8fVar2 = oq2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            l8fVar2.setVisibility(i4);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(nm.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(nm.V1(0.95f, 1.0f, a2));
                w61 w61Var2 = this.r1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                w61Var2.setVisibility(i5);
            }
            l8f l8fVar3 = this.z1;
            l8fVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            l8fVar3.setVisibility(i11);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.V;
        long j = this.n1;
        pq2 pq2Var = this.t1;
        if (i == i3) {
            if (((dxb) objArr[0]).id == j) {
                pq2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = mk7.A5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                bxb O0 = mk7.w1(this.a).O0(Long.valueOf(j));
                this.o1 = O0;
                pq2Var.a.setTitle(gj3.l(O0));
                pq2Var.h.g(this.o1, pq2Var.n);
            }
        }
    }

    @Override
    public final void k(yi3 yi3Var) {
        if (mk7.w1(this.a).S1().J(yi3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yi3Var.getDialogId(), fgb.a((ch9) yi3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void m0() {
        Paint paint = this.I1;
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            if (paint.getColor() != u0) {
                p0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void o(yi3 yi3Var) {
        TLRPC.TL_forumTopic g;
        if (yi3Var.getMessage() != null && (g = mk7.w1(this.a).m4.g(-yi3Var.getDialogId(), dc7.j2(this.a, yi3Var.getMessage().k, true, false))) != null) {
            lt4.m(this.s1, -yi3Var.getDialogId(), g, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        os1 os1Var = this.m1;
        if (os1Var.getCurrentPosition() > 0) {
            if (os1Var.getCurrentPosition() == 2) {
                fo0 fo0Var = this.l1;
                if (fo0Var.f) {
                    this.v1.d.i3.g1(1, this.N1.b);
                    fo0Var.a(false, true);
                    this.s0 = true;
                    jv4 jv4Var = this.x1;
                    nm.x1(jv4Var.r);
                    jv4Var.r.clearFocus();
                    return;
                }
            }
            os1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final boolean z() {
        if (!this.k1.f && !this.l1.f) {
            View currentView = this.m1.getCurrentView();
            if (currentView instanceof sq2) {
                return ((sq2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final boolean z0(v6f v6fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof aq2) {
            aq2 aq2Var = (aq2) obj;
            long j = aq2Var.a;
            bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-j));
            k2d b2 = mk7.w1(this.a).b2(Long.valueOf(j));
            e eVar = this.s1;
            if (b2 != null) {
                eVar.presentFragment(yv1.ra(b2.id));
                return true;
            } else if (!qe2.t0(O0) && !qe2.j0(O0)) {
                new vp2(getContext(), O0, new ac2(this, aq2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(yv1.ra(-O0.id));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(yi3 yi3Var) {
    }

    @Override
    public final void v(yi3 yi3Var) {
    }

    @Override
    public final void V(float f, int i) {
    }

    public uq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
