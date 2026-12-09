package defpackage;

import android.view.View;
public final class el implements bv3 {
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
    public final void a(fya fyaVar, boolean z, float f, float f2) {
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
                ux4 ux4Var = (ux4) obj2;
                rx4 rx4Var = (rx4) obj;
                tx4 tx4Var = ux4Var.h1;
                if (!z) {
                    tx4Var.setTranslationY(f3);
                    tx4Var.L = false;
                    ux4Var.j1 = null;
                    ux4Var.k1 = null;
                    if (rx4Var != null) {
                        rx4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public el(ux4 ux4Var, float f, rx4 rx4Var) {
        this.c = ux4Var;
        this.b = f;
        this.d = rx4Var;
    }
}
