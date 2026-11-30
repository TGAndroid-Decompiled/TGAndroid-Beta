package defpackage;

import android.view.View;
public final class d99 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final e99 e;

    public d99(e99 e99Var, View view, int i, float f, float f2) {
        this.e = e99Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        hv5 hv5Var = this.e.b;
        l99 l99Var = (l99) hv5Var.b;
        if (this == l99Var.R1) {
            l99Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            l99Var.n1(view, 0.0f, 0.0f, false);
            if (!((l99) hv5Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    l99 l99Var2 = (l99) hv5Var.b;
                    z89 z89Var = l99Var2.U0;
                    if (z89Var != null) {
                        z89Var.e(i, view);
                        return;
                    }
                    a99 a99Var = l99Var2.V0;
                    if (a99Var != null) {
                        a99Var.d(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
