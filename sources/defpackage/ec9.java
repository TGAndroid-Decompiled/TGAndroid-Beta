package defpackage;

import android.view.View;
public final class ec9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final fc9 e;

    public ec9(fc9 fc9Var, View view, int i, float f, float f2) {
        this.e = fc9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        dy5 dy5Var = this.e.b;
        mc9 mc9Var = (mc9) dy5Var.b;
        if (this == mc9Var.R1) {
            mc9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            mc9Var.r1(view, 0.0f, 0.0f, false);
            if (!((mc9) dy5Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    mc9 mc9Var2 = (mc9) dy5Var.b;
                    ac9 ac9Var = mc9Var2.U0;
                    if (ac9Var != null) {
                        ac9Var.c(i, view);
                        return;
                    }
                    bc9 bc9Var = mc9Var2.V0;
                    if (bc9Var != null) {
                        bc9Var.h(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
