package defpackage;

import android.view.View;
public final class lb9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final mb9 e;

    public lb9(mb9 mb9Var, View view, int i, float f, float f2) {
        this.e = mb9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        jx5 jx5Var = this.e.b;
        tb9 tb9Var = (tb9) jx5Var.b;
        if (this == tb9Var.R1) {
            tb9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            tb9Var.q1(view, 0.0f, 0.0f, false);
            if (!((tb9) jx5Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    tb9 tb9Var2 = (tb9) jx5Var.b;
                    hb9 hb9Var = tb9Var2.U0;
                    if (hb9Var != null) {
                        hb9Var.c(i, view);
                        return;
                    }
                    ib9 ib9Var = tb9Var2.V0;
                    if (ib9Var != null) {
                        ib9Var.h(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
