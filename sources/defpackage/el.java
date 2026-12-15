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
    public final void a(pza pzaVar, boolean z, float f, float f2) {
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
                ly4 ly4Var = (ly4) obj2;
                iy4 iy4Var = (iy4) obj;
                ky4 ky4Var = ly4Var.h1;
                if (!z) {
                    ky4Var.setTranslationY(f3);
                    ky4Var.L = false;
                    ly4Var.j1 = null;
                    ly4Var.k1 = null;
                    if (iy4Var != null) {
                        iy4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public el(ly4 ly4Var, float f, iy4 iy4Var) {
        this.c = ly4Var;
        this.b = f;
        this.d = iy4Var;
    }
}
