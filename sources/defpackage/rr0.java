package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class rr0 extends FrameLayout {
    public final w7b E;
    public final t8 F;
    public final o51 G;
    public final nx5 H;
    public boolean I;
    public boolean J;
    public final or0 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public final Rect W;
    public nab a;
    public final xka a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final jr0 f;
    public final oec h;
    public final fd3 n;
    public final vma r;
    public final lr0 s;
    public final mr0 w;
    public final qr0 x;
    public final nr0 y;

    public rr0(xka xkaVar, Context context) {
        super(context);
        this.a0 = xkaVar;
        this.d = Utilities.j(sja.q1, 6, 2);
        this.e = Utilities.j(sja.q1, 6, 2);
        this.I = false;
        this.J = false;
        this.W = new Rect();
        oec oecVar = new oec();
        this.h = oecVar;
        oecVar.O = new ir0(this, (byte) 1);
        oecVar.x1(this.d);
        fd3 fd3Var = new fd3();
        this.n = fd3Var;
        fd3Var.n(280L);
        fd3Var.o(q53.h);
        fd3Var.m = false;
        jr0 jr0Var = new jr0(this, context);
        this.f = jr0Var;
        jr0Var.setScrollingTouchSlop(1);
        jr0Var.setPinnedSectionOffsetY(-gl.M(2.0f));
        jr0Var.setPadding(0, 0, 0, 0);
        jr0Var.setItemAnimator(null);
        jr0Var.setClipToPadding(false);
        jr0Var.setSectionsType(2);
        jr0Var.setLayoutManager(oecVar);
        addView(jr0Var, rxe.c(-1.0f, -1));
        jr0Var.i(new kr0(this, (byte) 0));
        jr0Var.setOnItemClickListener(new u(this, (byte) 7));
        jr0Var.setOnItemLongClickListener(new ng0(this, (byte) 11));
        ?? qb9Var = new qb9(context, null);
        this.r = qb9Var;
        lr0 lr0Var = new lr0(this, (byte) 0);
        this.s = lr0Var;
        qb9Var.setLayoutManager(lr0Var);
        qb9Var.i(new kr0(this, (byte) 1));
        lr0Var.x1(this.e);
        qb9Var.setVisibility(8);
        addView((View) qb9Var, rxe.c(-1.0f, -1));
        mr0 mr0Var = new mr0(this, context);
        this.w = mr0Var;
        jr0Var.setAdapter(mr0Var);
        qr0 qr0Var = new qr0(this, getContext());
        mr0Var.f = qr0Var;
        this.x = qr0Var;
        qb9Var.setAdapter(qr0Var);
        nr0 nr0Var = new nr0(this, context);
        this.y = nr0Var;
        nr0Var.x = false;
        w7b w7bVar = new w7b(context, nr0Var, 1, null);
        this.E = w7bVar;
        w7bVar.setVisibility(8);
        w7bVar.setAnimateLayoutChange(true);
        addView(w7bVar, rxe.c(-1.0f, -1));
        w7bVar.setOnTouchListener(new p8((byte) 18));
        w7bVar.e(true, false);
        w7bVar.b.setVisibility(8);
        w7bVar.d.setText(ue6.M0(2131746417, null));
        w7bVar.e.setText(ue6.G(fg7.s1(xkaVar.b).l4.B2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = ue6.M0(2131746421, null);
        o51 o51Var = w7bVar.f;
        o51Var.i(M0, false, true);
        o51Var.setVisibility(0);
        o51Var.setOnClickListener(new hr0(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.F = t8Var;
        int i = zsb.y6;
        vsb vsbVar = xkaVar.c;
        xtb.X(t8Var, i, vsbVar);
        t8Var.setText(ue6.M0(2131746422, null));
        t8Var.setTextSize(1, 14.0f);
        t8Var.setTextAlignment(4);
        t8Var.setGravity(17);
        t8Var.setTypeface(gl.o());
        LinearLayout.LayoutParams t = rxe.t(165, -2, 17, 0, 17, 0, 12);
        ntb ntbVar = w7bVar.a;
        ntbVar.addView(t8Var, t);
        o51 o51Var2 = new o51(vsbVar, context, false);
        this.G = o51Var2;
        o51Var2.setMinWidth(gl.M(200.0f));
        ntbVar.addView(o51Var2, rxe.r(-2, 44, 17));
        w7bVar.addView(nr0Var, 0, rxe.c(-1.0f, -1));
        jr0Var.setEmptyView(w7bVar);
        jr0Var.X1 = true;
        jr0Var.Y1 = false;
        nx5 nx5Var = new nx5(new c20(this, (byte) 1));
        this.H = nx5Var;
        nx5Var.h(jr0Var);
        or0 or0Var = new or0(context, vsbVar);
        this.K = or0Var;
        addView(or0Var, rxe.e(-1, -2, 48));
    }

    public final void a() {
        boolean z;
        if (this.b) {
            float f = this.c;
            float f2 = 1.0f;
            int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
            vma vmaVar = this.r;
            jr0 jr0Var = this.f;
            if (i == 0) {
                this.b = false;
                int i2 = this.e;
                this.d = i2;
                this.a0.E = i2;
                sja.E(i2);
                mr0 mr0Var = this.w;
                int b = mr0Var.b();
                vmaVar.setVisibility(8);
                int i3 = this.d;
                oec oecVar = this.h;
                oecVar.x1(i3);
                jr0Var.c0();
                jr0Var.invalidate();
                if (mr0Var.b() == b) {
                    gl.W3(jr0Var);
                } else {
                    mr0Var.f();
                }
                int i4 = this.T;
                if (i4 >= 0) {
                    View m = this.s.m(i4);
                    if (m != null) {
                        this.U = m.getTop();
                    }
                    oecVar.g1(this.T, (-jr0Var.getPaddingTop()) + this.U);
                }
            } else if (f == 0.0f) {
                this.b = false;
                vmaVar.setVisibility(8);
                jr0Var.invalidate();
            } else {
                if (f > 0.2f) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    f2 = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
                ofFloat.addUpdateListener(new me0(this, (byte) 1));
                ofFloat.addListener(new y7((byte) 7, this, z));
                ofFloat.setInterpolator(q53.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
            }
        }
    }

    public final void b(boolean z) {
        int i;
        int i2;
        if (!this.b && !this.a0.H.F1) {
            int i3 = this.d;
            if (!z) {
                i = 1;
            } else {
                i = -1;
            }
            int i4 = i3 + i;
            if (i4 > 6) {
                if (!z) {
                    i4 = 9;
                } else {
                    i4 = 6;
                }
            }
            if (this.I) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            int j = Utilities.j(i4, 6, i2);
            this.e = j;
            if (j != this.d && !this.I) {
                vma vmaVar = this.r;
                vmaVar.setVisibility(0);
                vmaVar.setAdapter(this.x);
                vmaVar.setPadding(vmaVar.getPaddingLeft(), 0, vmaVar.getPaddingRight(), this.K.getMeasuredHeight() + gl.M(42.0f));
                lr0 lr0Var = this.s;
                lr0Var.x1(j);
                vmaVar.c0();
                lr0Var.O = new ir0(this, (byte) 0);
                gl.W3(this.f);
                this.b = true;
                this.c = 0.0f;
                int i5 = this.T;
                if (i5 >= 0) {
                    lr0Var.g1(i5, this.U - vmaVar.getPaddingTop());
                }
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr0.c():void");
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jr0 jr0Var = this.f;
        jr0Var.setPadding(jr0Var.getPaddingLeft(), jr0Var.f3, jr0Var.getPaddingRight(), this.K.getMeasuredHeight() + gl.M(42.0f));
    }

    public void setList(nab nabVar) {
        if (this.a != nabVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = nabVar;
        mr0 mr0Var = this.w;
        mr0Var.e = nabVar;
        if (mr0Var != mr0Var.s.x) {
            mr0Var.M();
        }
        mr0Var.f();
        qr0 qr0Var = this.x;
        qr0Var.e = nabVar;
        if (qr0Var != qr0Var.s.x) {
            qr0Var.M();
        }
        qr0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, gl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
