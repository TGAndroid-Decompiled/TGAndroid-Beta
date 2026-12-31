package defpackage;

import android.view.View;
public final class sl implements pu3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public sl(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(ata ataVar, boolean z, float f, float f2) {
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
                vw4 vw4Var = (vw4) obj2;
                sw4 sw4Var = (sw4) obj;
                uw4 uw4Var = vw4Var.k1;
                if (!z) {
                    uw4Var.setTranslationY(f3);
                    uw4Var.O = false;
                    vw4Var.m1 = null;
                    vw4Var.n1 = null;
                    if (sw4Var != null) {
                        sw4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public sl(vw4 vw4Var, float f, sw4 sw4Var) {
        this.c = vw4Var;
        this.b = f;
        this.d = sw4Var;
    }
}
