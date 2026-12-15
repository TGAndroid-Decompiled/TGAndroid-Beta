package defpackage;

import android.view.View;
public final class el implements pv3 {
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
    public final void a(mza mzaVar, boolean z, float f, float f2) {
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
                iy4 iy4Var = (iy4) obj2;
                fy4 fy4Var = (fy4) obj;
                hy4 hy4Var = iy4Var.h1;
                if (!z) {
                    hy4Var.setTranslationY(f3);
                    hy4Var.L = false;
                    iy4Var.j1 = null;
                    iy4Var.k1 = null;
                    if (fy4Var != null) {
                        fy4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public el(iy4 iy4Var, float f, fy4 fy4Var) {
        this.c = iy4Var;
        this.b = f;
        this.d = fy4Var;
    }
}
