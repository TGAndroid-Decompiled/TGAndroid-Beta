package defpackage;

import android.view.View;
public final class dl implements zu3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public dl(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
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
                sx4 sx4Var = (sx4) obj2;
                px4 px4Var = (px4) obj;
                rx4 rx4Var = sx4Var.h1;
                if (!z) {
                    rx4Var.setTranslationY(f3);
                    rx4Var.L = false;
                    sx4Var.j1 = null;
                    sx4Var.k1 = null;
                    if (px4Var != null) {
                        px4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dl(sx4 sx4Var, float f, px4 px4Var) {
        this.c = sx4Var;
        this.b = f;
        this.d = px4Var;
    }
}
