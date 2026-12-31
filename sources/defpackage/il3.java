package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class il3 extends FrameLayout {
    public static final int P = 0;
    public wa9 H;
    public boolean I;
    public ck3 J;
    public ul3 K;
    public boolean L;
    public final lj3 M;
    public final lj3 N;
    public final jl3 O;
    public fl3 a;
    public yq b;
    public mj3 c;
    public rj3 d;
    public cy5 e;
    public hl3 f;
    public int h;
    public qj3 n;
    public vz6 r;
    public int s;
    public byte w;
    public zm4 x;
    public kj3 y;

    public il3(jl3 jl3Var, Context context) {
        super(context);
        this.O = jl3Var;
        this.M = new lj3(this, (byte) 1);
        this.N = new lj3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!jl3.c1(this.O)) {
            lj3 lj3Var = this.N;
            if (z) {
                pm.r(lj3Var);
                this.a.setItemAnimator(this.y);
                lj3Var.run();
            } else if (this.L) {
            } else {
                this.L = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                pm.i3(lj3Var, 36L);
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
        il3 il3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            jl3 jl3Var = this.O;
            if (jl3Var.m3 && (il3Var = jl3Var.i0[0]) == this) {
                jl3Var.D0.j(Math.abs(il3Var.getTranslationX()) / jl3Var.i0[0].getMeasuredWidth(), jl3Var.i0[1].h);
            }
            jl3.f0(jl3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            jl3.e0(this.O).g();
        }
        super.setTranslationY(f);
    }
}
