package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class c6 extends f6 {
    public final byte d = 1;
    public final FrameLayout e;

    public c6(ri3 ri3Var, Context context, si4 si4Var) {
        super(context, null, si4Var);
        this.e = ri3Var;
    }

    @Override
    public final void f(fd9 fd9Var) {
        byte b = this.d;
        FrameLayout frameLayout = this.e;
        switch (b) {
            case 0:
                super.f(fd9Var);
                float totalVisibility = getTotalVisibility();
                b6 b6Var = ((x10) frameLayout).G0;
                if (b6Var != null) {
                    b6Var.setTranslationY(totalVisibility * gl.M(-11.0f));
                    return;
                }
                return;
            default:
                super.f(fd9Var);
                ((ri3) frameLayout).invalidate();
                return;
        }
    }

    public c6(x10 x10Var, Context context, kqb kqbVar, si4 si4Var) {
        super(context, kqbVar, si4Var);
        this.e = x10Var;
    }
}
