package defpackage;

import android.view.View;
public final class jk implements yt3 {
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
    public final void a(tua tuaVar, boolean z, float f, float f2) {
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
                hw4 hw4Var = (hw4) obj2;
                ew4 ew4Var = (ew4) obj;
                gw4 gw4Var = hw4Var.h1;
                if (!z) {
                    gw4Var.setTranslationY(f3);
                    gw4Var.L = false;
                    hw4Var.j1 = null;
                    hw4Var.k1 = null;
                    if (ew4Var != null) {
                        ew4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public jk(hw4 hw4Var, float f, ew4 ew4Var) {
        this.c = hw4Var;
        this.b = f;
        this.d = ew4Var;
    }
}
