package defpackage;

import android.view.View;
public final class ld9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final md9 e;

    public ld9(md9 md9Var, View view, int i, float f, float f2) {
        this.e = md9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        oy5 oy5Var = this.e.b;
        td9 td9Var = (td9) oy5Var.b;
        if (this == td9Var.R1) {
            td9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            td9Var.q1(view, 0.0f, 0.0f, false);
            if (!((td9) oy5Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    td9 td9Var2 = (td9) oy5Var.b;
                    hd9 hd9Var = td9Var2.U0;
                    if (hd9Var != null) {
                        hd9Var.c(i, view);
                        return;
                    }
                    id9 id9Var = td9Var2.V0;
                    if (id9Var != null) {
                        id9Var.f(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
