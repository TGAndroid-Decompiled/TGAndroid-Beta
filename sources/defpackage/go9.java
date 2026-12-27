package defpackage;

import android.view.View;
public final class go9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final ho9 e;

    public go9(ho9 ho9Var, View view, int i, float f, float f2) {
        this.e = ho9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        z66 z66Var = this.e.b;
        oo9 oo9Var = (oo9) z66Var.b;
        if (this == oo9Var.U1) {
            oo9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            oo9Var.s1(view, 0.0f, 0.0f, false);
            if (!((oo9) z66Var.b).T1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    oo9 oo9Var2 = (oo9) z66Var.b;
                    co9 co9Var = oo9Var2.X0;
                    if (co9Var != null) {
                        co9Var.e(i, view);
                        return;
                    }
                    do9 do9Var = oo9Var2.Y0;
                    if (do9Var != null) {
                        do9Var.d(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
