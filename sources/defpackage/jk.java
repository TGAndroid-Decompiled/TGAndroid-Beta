package defpackage;

import android.view.View;
public final class jk implements xt3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public jk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(qua quaVar, boolean z, float f, float f2) {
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
                gw4 gw4Var = (gw4) obj2;
                dw4 dw4Var = (dw4) obj;
                fw4 fw4Var = gw4Var.h1;
                if (!z) {
                    fw4Var.setTranslationY(f3);
                    fw4Var.L = false;
                    gw4Var.j1 = null;
                    gw4Var.k1 = null;
                    if (dw4Var != null) {
                        dw4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public jk(gw4 gw4Var, float f, dw4 dw4Var) {
        this.c = gw4Var;
        this.b = f;
        this.d = dw4Var;
    }
}
