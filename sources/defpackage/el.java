package defpackage;

import android.view.View;
public final class el implements nv3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public el(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(jza jzaVar, boolean z, float f, float f2) {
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
                gy4 gy4Var = (gy4) obj2;
                dy4 dy4Var = (dy4) obj;
                fy4 fy4Var = gy4Var.h1;
                if (!z) {
                    fy4Var.setTranslationY(f3);
                    fy4Var.L = false;
                    gy4Var.j1 = null;
                    gy4Var.k1 = null;
                    if (dy4Var != null) {
                        dy4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public el(gy4 gy4Var, float f, dy4 dy4Var) {
        this.c = gy4Var;
        this.b = f;
        this.d = dy4Var;
    }
}
