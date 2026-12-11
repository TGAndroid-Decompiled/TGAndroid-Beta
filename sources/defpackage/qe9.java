package defpackage;

import android.view.View;
public final class qe9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final re9 e;

    public qe9(re9 re9Var, View view, int i, float f, float f2) {
        this.e = re9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        vz5 vz5Var = this.e.b;
        ye9 ye9Var = (ye9) vz5Var.b;
        if (this == ye9Var.R1) {
            ye9Var.R1 = null;
        }
        View view = this.a;
        if (view != null) {
            ye9Var.r1(view, 0.0f, 0.0f, false);
            if (!((ye9) vz5Var.b).Q1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    ye9 ye9Var2 = (ye9) vz5Var.b;
                    me9 me9Var = ye9Var2.U0;
                    if (me9Var != null) {
                        me9Var.d(i, view);
                        return;
                    }
                    ne9 ne9Var = ye9Var2.V0;
                    if (ne9Var != null) {
                        ne9Var.c(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
