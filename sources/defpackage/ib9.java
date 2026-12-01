package defpackage;

import android.view.View;
public final class ib9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final jb9 e;

    public ib9(jb9 jb9Var, View view, int i, float f, float f2) {
        this.e = jb9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        ix5 ix5Var = this.e.b;
        qb9 qb9Var = (qb9) ix5Var.b;
        if (this == qb9Var.R1) {
            qb9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            qb9Var.q1(view, 0.0f, 0.0f, false);
            if (!((qb9) ix5Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    qb9 qb9Var2 = (qb9) ix5Var.b;
                    eb9 eb9Var = qb9Var2.U0;
                    if (eb9Var != null) {
                        eb9Var.c(i, view);
                        return;
                    }
                    fb9 fb9Var = qb9Var2.V0;
                    if (fb9Var != null) {
                        fb9Var.h(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
