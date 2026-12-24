package defpackage;

import android.view.View;
public final class fm implements lz3 {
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
    public final void a(g9b g9bVar, boolean z, float f, float f2) {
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
                q35 q35Var = (q35) obj2;
                n35 n35Var = (n35) obj;
                p35 p35Var = q35Var.k1;
                if (!z) {
                    p35Var.setTranslationY(f3);
                    p35Var.O = false;
                    q35Var.m1 = null;
                    q35Var.n1 = null;
                    if (n35Var != null) {
                        n35Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public fm(q35 q35Var, float f, n35 n35Var) {
        this.c = q35Var;
        this.b = f;
        this.d = n35Var;
    }
}
