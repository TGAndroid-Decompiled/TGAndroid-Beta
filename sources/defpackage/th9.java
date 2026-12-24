package defpackage;

import android.view.View;
public final class th9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final uh9 e;

    public th9(uh9 uh9Var, View view, int i, float f, float f2) {
        this.e = uh9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        h16 h16Var = this.e.b;
        bi9 bi9Var = (bi9) h16Var.b;
        if (this == bi9Var.R1) {
            bi9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            bi9Var.s1(view, 0.0f, 0.0f, false);
            if (!((bi9) h16Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    bi9 bi9Var2 = (bi9) h16Var.b;
                    ph9 ph9Var = bi9Var2.U0;
                    if (ph9Var != null) {
                        ph9Var.e(i, view);
                        return;
                    }
                    qh9 qh9Var = bi9Var2.V0;
                    if (qh9Var != null) {
                        qh9Var.f(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
