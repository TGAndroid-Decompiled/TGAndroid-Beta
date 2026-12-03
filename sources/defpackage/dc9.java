package defpackage;

import android.view.View;
public final class dc9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final ec9 e;

    public dc9(ec9 ec9Var, View view, int i, float f, float f2) {
        this.e = ec9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        cy5 cy5Var = this.e.b;
        lc9 lc9Var = (lc9) cy5Var.b;
        if (this == lc9Var.R1) {
            lc9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            lc9Var.r1(view, 0.0f, 0.0f, false);
            if (!((lc9) cy5Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    lc9 lc9Var2 = (lc9) cy5Var.b;
                    zb9 zb9Var = lc9Var2.U0;
                    if (zb9Var != null) {
                        zb9Var.c(i, view);
                        return;
                    }
                    ac9 ac9Var = lc9Var2.V0;
                    if (ac9Var != null) {
                        ac9Var.h(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
