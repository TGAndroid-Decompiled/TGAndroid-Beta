package defpackage;

import android.view.View;
public final class dm implements fz3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public dm(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(z8b z8bVar, boolean z, float f, float f2) {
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
                l35 l35Var = (l35) obj2;
                i35 i35Var = (i35) obj;
                k35 k35Var = l35Var.k1;
                if (!z) {
                    k35Var.setTranslationY(f3);
                    k35Var.O = false;
                    l35Var.m1 = null;
                    l35Var.n1 = null;
                    if (i35Var != null) {
                        i35Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public dm(l35 l35Var, float f, i35 i35Var) {
        this.c = l35Var;
        this.b = f;
        this.d = i35Var;
    }
}
