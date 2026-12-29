package defpackage;

import android.view.View;
public final class ug9 implements Runnable {
    public final View a;
    public final int b;
    public final float c;
    public final float d;
    public final vg9 e;

    public ug9(vg9 vg9Var, View view, int i, float f, float f2) {
        this.e = vg9Var;
        this.a = view;
        this.b = i;
        this.c = f;
        this.d = f2;
    }

    @Override
    public final void run() {
        i16 i16Var = this.e.b;
        ch9 ch9Var = (ch9) i16Var.b;
        if (this == ch9Var.U1) {
            ch9Var.U1 = null;
        }
        View view = this.a;
        if (view != null) {
            ch9Var.s1(view, 0.0f, 0.0f, false);
            if (!((ch9) i16Var.b).T1) {
                try {
                    view.playSoundEffect(0);
                } catch (Exception unused) {
                }
                view.sendAccessibilityEvent(1);
                int i = this.b;
                if (i != -1) {
                    ch9 ch9Var2 = (ch9) i16Var.b;
                    qg9 qg9Var = ch9Var2.X0;
                    if (qg9Var != null) {
                        qg9Var.f(i, view);
                        return;
                    }
                    rg9 rg9Var = ch9Var2.Y0;
                    if (rg9Var != null) {
                        rg9Var.e(this.c - view.getX(), this.d - view.getY(), i, view);
                    }
                }
            }
        }
    }
}
