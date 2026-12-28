package defpackage;

import android.view.View;
public final class cf9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final df9 e;

    public cf9(df9 df9Var, View view, int i, float f, float f2) {
        this.e = df9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        h16 h16Var = this.e.b;
        kf9 kf9Var = (kf9) h16Var.b;
        if (this == kf9Var.U1) {
            kf9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            kf9Var.s1(view, 0.0f, 0.0f, false);
            if (!((kf9) h16Var.b).T1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    kf9 kf9Var2 = (kf9) h16Var.b;
                    ye9 ye9Var = kf9Var2.X0;
                    if (ye9Var != null) {
                        ye9Var.f(i, view);
                        return;
                    }
                    ze9 ze9Var = kf9Var2.Y0;
                    if (ze9Var != null) {
                        ze9Var.e(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
