package defpackage;

import android.view.View;
public final class fl implements dy3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public fl(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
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
                m25 m25Var = (m25) obj2;
                j25 j25Var = (j25) obj;
                l25 l25Var = m25Var.k1;
                if (!z) {
                    l25Var.setTranslationY(f3);
                    l25Var.O = false;
                    m25Var.m1 = null;
                    m25Var.n1 = null;
                    if (j25Var != null) {
                        j25Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public fl(m25 m25Var, float f, j25 j25Var) {
        this.c = m25Var;
        this.b = f;
        this.d = j25Var;
    }
}
