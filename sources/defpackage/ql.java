package defpackage;

import android.view.View;
public final class ql implements ew3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public ql(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(xxa xxaVar, boolean z, float f, float f2) {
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
                kz4 kz4Var = (kz4) obj2;
                hz4 hz4Var = (hz4) obj;
                jz4 jz4Var = kz4Var.k1;
                if (!z) {
                    jz4Var.setTranslationY(f3);
                    jz4Var.O = false;
                    kz4Var.m1 = null;
                    kz4Var.n1 = null;
                    if (hz4Var != null) {
                        hz4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ql(kz4 kz4Var, float f, hz4 hz4Var) {
        this.c = kz4Var;
        this.b = f;
        this.d = hz4Var;
    }
}
