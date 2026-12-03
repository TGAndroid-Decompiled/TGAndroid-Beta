package defpackage;

import android.view.View;
public final class rk implements ru3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public rk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(mva mvaVar, boolean z, float f, float f2) {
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
                ax4 ax4Var = (ax4) obj2;
                xw4 xw4Var = (xw4) obj;
                zw4 zw4Var = ax4Var.h1;
                if (!z) {
                    zw4Var.setTranslationY(f3);
                    zw4Var.L = false;
                    ax4Var.j1 = null;
                    ax4Var.k1 = null;
                    if (xw4Var != null) {
                        xw4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public rk(ax4 ax4Var, float f, xw4 xw4Var) {
        this.c = ax4Var;
        this.b = f;
        this.d = xw4Var;
    }
}
