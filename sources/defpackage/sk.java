package defpackage;

import android.view.View;
public final class sk implements su3 {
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
                cx4 cx4Var = (cx4) obj2;
                zw4 zw4Var = (zw4) obj;
                bx4 bx4Var = cx4Var.h1;
                if (!z) {
                    bx4Var.setTranslationY(f3);
                    bx4Var.L = false;
                    cx4Var.j1 = null;
                    cx4Var.k1 = null;
                    if (zw4Var != null) {
                        zw4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public sk(cx4 cx4Var, float f, zw4 zw4Var) {
        this.c = cx4Var;
        this.b = f;
        this.d = zw4Var;
    }
}
