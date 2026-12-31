package defpackage;

import android.view.View;
public final class tj3 extends gp {
    public final byte b;
    public final jl3 c;

    public tj3(jl3 jl3Var, byte b) {
        super("animationValue", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = jl3Var;
                super("viewPagerTranslation", (byte) 0);
                return;
            default:
                this.c = jl3Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((jl3) obj).f5(f);
                return;
            default:
                jl3 jl3Var = this.c;
                jl3Var.M0 = f;
                ((View) obj).setTranslationY(jl3Var.N0 + f);
                jl3Var.i3();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        jl3 jl3Var = this.c;
        switch (b) {
            case 0:
                jl3 jl3Var2 = (jl3) obj;
                return Float.valueOf(jl3Var.R);
            default:
                View view = (View) obj;
                return Float.valueOf(jl3Var.M0);
        }
    }
}
