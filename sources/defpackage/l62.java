package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class l62 implements Runnable {
    public final byte a;
    public final w62 b;

    public l62(w62 w62Var, byte b) {
        this.a = b;
        this.b = w62Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w62 w62Var = this.b;
        switch (b) {
            case 0:
                if (!w62Var.E0) {
                    w62Var.D0.setVisibility(4);
                    return;
                }
                return;
            case 1:
                w62Var.n0();
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = w62Var.k0;
                d42 d42Var = w62Var.d;
                if (!w62Var.c0 && !w62Var.b1 && !d42Var.Q && w62Var.Z0 && w62Var.h1 == null && editTextBoldCursor.hasFocus() && w62Var.isShown()) {
                    d42Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 3:
                if (!w62Var.c0 && w62Var.Z0 && w62Var.isShown()) {
                    w62Var.q0();
                    return;
                }
                return;
            case 4:
                if (!w62Var.c0) {
                    float f = w62Var.B0;
                    if (f < 1.0f && w62Var.A0 == null) {
                        j7b j7bVar = new j7b(new ns4(f));
                        w62Var.A0 = j7bVar;
                        k7b k7bVar = new k7b(1.0f);
                        k7bVar.a(0.55f);
                        k7bVar.b(65.0f);
                        j7bVar.m = k7bVar;
                        w62Var.A0.f(0.001f);
                        w62Var.A0.b(new z20(w62Var, (byte) 3));
                        w62Var.A0.a(new ey0(w62Var, (byte) 5));
                        w62Var.A0.h();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                w62Var.k1 = false;
                return;
            default:
                if (w62Var.Z0 && !w62Var.c0) {
                    w62Var.p0();
                    if (w62Var.a1) {
                        w62Var.q0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
