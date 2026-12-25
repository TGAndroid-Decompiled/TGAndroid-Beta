package defpackage;

import android.view.View;
public final class fm implements jz3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public fm(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(h8b h8bVar, boolean z, float f, float f2) {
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
                o35 o35Var = (o35) obj2;
                l35 l35Var = (l35) obj;
                n35 n35Var = o35Var.k1;
                if (!z) {
                    n35Var.setTranslationY(f3);
                    n35Var.O = false;
                    o35Var.m1 = null;
                    o35Var.n1 = null;
                    if (l35Var != null) {
                        l35Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public fm(o35 o35Var, float f, l35 l35Var) {
        this.c = o35Var;
        this.b = f;
        this.d = l35Var;
    }
}
