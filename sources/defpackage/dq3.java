package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class dq3 extends FrameLayout {
    public static final int P = 0;
    public zm9 H;
    public boolean I;
    public uo3 J;
    public pq3 K;
    public boolean L;
    public final eo3 M;
    public final eo3 N;
    public final eq3 O;
    public aq3 a;
    public lr b;
    public fo3 c;
    public jo3 d;
    public j76 e;
    public cq3 f;
    public int h;
    public io3 n;
    public c97 r;
    public int s;
    public byte w;
    public nt4 x;
    public do3 y;

    public dq3(eq3 eq3Var, Context context) {
        super(context);
        this.O = eq3Var;
        this.M = new eo3(this, (byte) 1);
        this.N = new eo3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!eq3.c1(this.O)) {
            eo3 eo3Var = this.N;
            if (z) {
                cn.r(eo3Var);
                this.a.setItemAnimator(this.y);
                eo3Var.run();
            } else if (this.L) {
            } else {
                this.L = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                cn.h3(eo3Var, 36L);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override
    public void setTranslationX(float f) {
        dq3 dq3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            eq3 eq3Var = this.O;
            if (eq3Var.m3 && (dq3Var = eq3Var.i0[0]) == this) {
                eq3Var.D0.j(Math.abs(dq3Var.getTranslationX()) / eq3Var.i0[0].getMeasuredWidth(), eq3Var.i0[1].h);
            }
            eq3.h0(eq3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            eq3.g0(this.O).g();
        }
        super.setTranslationY(f);
    }
}
