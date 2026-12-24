package defpackage;

import android.view.View;
public final class mo9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final no9 e;

    public mo9(no9 no9Var, View view, int i, float f, float f2) {
        this.e = no9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        h76 h76Var = this.e.b;
        uo9 uo9Var = (uo9) h76Var.b;
        if (this == uo9Var.U1) {
            uo9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            uo9Var.s1(view, 0.0f, 0.0f, false);
            if (!((uo9) h76Var.b).T1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    uo9 uo9Var2 = (uo9) h76Var.b;
                    io9 io9Var = uo9Var2.X0;
                    if (io9Var != null) {
                        io9Var.d(i, view);
                        return;
                    }
                    jo9 jo9Var = uo9Var2.Y0;
                    if (jo9Var != null) {
                        jo9Var.f(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
