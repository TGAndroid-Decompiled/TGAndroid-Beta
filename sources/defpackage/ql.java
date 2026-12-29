package defpackage;

import android.view.View;
public final class ql implements fw3 {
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
    public final void a(sza szaVar, boolean z, float f, float f2) {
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
                lz4 lz4Var = (lz4) obj2;
                iz4 iz4Var = (iz4) obj;
                kz4 kz4Var = lz4Var.k1;
                if (!z) {
                    kz4Var.setTranslationY(f3);
                    kz4Var.O = false;
                    lz4Var.m1 = null;
                    lz4Var.n1 = null;
                    if (iz4Var != null) {
                        iz4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ql(lz4 lz4Var, float f, iz4 iz4Var) {
        this.c = lz4Var;
        this.b = f;
        this.d = iz4Var;
    }
}
