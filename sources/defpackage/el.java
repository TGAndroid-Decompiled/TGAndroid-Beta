package defpackage;

import android.view.View;
public final class el implements qv3 {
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
    public final void a(nza nzaVar, boolean z, float f, float f2) {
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
                jy4 jy4Var = (jy4) obj2;
                gy4 gy4Var = (gy4) obj;
                iy4 iy4Var = jy4Var.h1;
                if (!z) {
                    iy4Var.setTranslationY(f3);
                    iy4Var.L = false;
                    jy4Var.j1 = null;
                    jy4Var.k1 = null;
                    if (gy4Var != null) {
                        gy4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public el(jy4 jy4Var, float f, gy4 gy4Var) {
        this.c = jy4Var;
        this.b = f;
        this.d = gy4Var;
    }
}
