package defpackage;

import android.view.View;
public final class el implements rv3 {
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
    public final void a(l1b l1bVar, boolean z, float f, float f2) {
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
                py4 py4Var = (py4) obj2;
                my4 my4Var = (my4) obj;
                oy4 oy4Var = py4Var.h1;
                if (!z) {
                    oy4Var.setTranslationY(f3);
                    oy4Var.L = false;
                    py4Var.j1 = null;
                    py4Var.k1 = null;
                    if (my4Var != null) {
                        my4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public el(py4 py4Var, float f, my4 my4Var) {
        this.c = py4Var;
        this.b = f;
        this.d = my4Var;
    }
}
