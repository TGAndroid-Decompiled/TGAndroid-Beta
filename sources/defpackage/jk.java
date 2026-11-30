package defpackage;

import android.view.View;
public final class jk implements zs3 {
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
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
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
                xu4 xu4Var = (xu4) obj2;
                uu4 uu4Var = (uu4) obj;
                wu4 wu4Var = xu4Var.l1;
                if (!z) {
                    wu4Var.setTranslationY(f3);
                    wu4Var.L = false;
                    xu4Var.n1 = null;
                    xu4Var.o1 = null;
                    if (uu4Var != null) {
                        uu4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public jk(xu4 xu4Var, float f, uu4 uu4Var) {
        this.c = xu4Var;
        this.b = f;
        this.d = uu4Var;
    }
}
