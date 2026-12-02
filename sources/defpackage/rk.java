package defpackage;

import android.view.View;
public final class rk implements ru3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public rk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.d;
        float f3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) obj2;
                View view = (View) obj;
                if (runnable != null) {
                    runnable.run();
                }
                view.setTranslationX(f3);
                view.setTag(2131296665, null);
                view.setTag(2131296666, null);
                return;
            default:
                bx4 bx4Var = (bx4) obj2;
                yw4 yw4Var = (yw4) obj;
                ax4 ax4Var = bx4Var.h1;
                if (!z) {
                    ax4Var.setTranslationY(f3);
                    ax4Var.L = false;
                    bx4Var.j1 = null;
                    bx4Var.k1 = null;
                    if (yw4Var != null) {
                        yw4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rk(bx4 bx4Var, float f, yw4 yw4Var) {
        this.c = bx4Var;
        this.b = f;
        this.d = yw4Var;
    }
}
