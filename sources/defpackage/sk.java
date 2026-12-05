package defpackage;

import android.view.View;
public final class sk implements tu3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public sk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(axa axaVar, boolean z, float f, float f2) {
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
                kx4 kx4Var = (kx4) obj2;
                hx4 hx4Var = (hx4) obj;
                jx4 jx4Var = kx4Var.h1;
                if (!z) {
                    jx4Var.setTranslationY(f3);
                    jx4Var.L = false;
                    kx4Var.j1 = null;
                    kx4Var.k1 = null;
                    if (hx4Var != null) {
                        hx4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public sk(kx4 kx4Var, float f, hx4 hx4Var) {
        this.c = kx4Var;
        this.b = f;
        this.d = hx4Var;
    }
}
