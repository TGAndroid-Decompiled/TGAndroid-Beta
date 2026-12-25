package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class g72 implements Runnable {
    public final byte a;
    public final r72 b;

    public g72(r72 r72Var, byte b) {
        this.a = b;
        this.b = r72Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r72 r72Var = this.b;
        switch (b) {
            case 0:
                if (!r72Var.E0) {
                    r72Var.D0.setVisibility(4);
                    return;
                }
                return;
            case 1:
                r72Var.n0();
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = r72Var.k0;
                y42 y42Var = r72Var.d;
                if (!r72Var.c0 && !r72Var.b1 && !y42Var.Q && r72Var.Z0 && r72Var.h1 == null && editTextBoldCursor.hasFocus() && r72Var.isShown()) {
                    y42Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 3:
                if (!r72Var.c0 && r72Var.Z0 && r72Var.isShown()) {
                    r72Var.q0();
                    return;
                }
                return;
            case 4:
                if (!r72Var.c0) {
                    float f = r72Var.B0;
                    if (f < 1.0f && r72Var.A0 == null) {
                        h8b h8bVar = new h8b(new rt4(f));
                        r72Var.A0 = h8bVar;
                        i8b i8bVar = new i8b(1.0f);
                        i8bVar.a(0.55f);
                        i8bVar.b(65.0f);
                        h8bVar.m = i8bVar;
                        r72Var.A0.f(0.001f);
                        r72Var.A0.b(new a40(r72Var, (byte) 3));
                        r72Var.A0.a(new cz0(r72Var, (byte) 5));
                        r72Var.A0.h();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                r72Var.k1 = false;
                return;
            default:
                if (r72Var.Z0 && !r72Var.c0) {
                    r72Var.p0();
                    if (r72Var.a1) {
                        r72Var.q0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
