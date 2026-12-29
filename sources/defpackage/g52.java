package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class g52 implements Runnable {
    public final byte a;
    public final n52 b;

    public g52(n52 n52Var, byte b) {
        this.a = b;
        this.b = n52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n52 n52Var = this.b;
        switch (b) {
            case 0:
                if (n52Var.Z0 && !n52Var.c0) {
                    n52Var.q0();
                    if (n52Var.a1) {
                        n52Var.r0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (!n52Var.E0) {
                    n52Var.D0.setVisibility(4);
                    return;
                }
                return;
            case 2:
                n52Var.o0();
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = n52Var.k0;
                w22 w22Var = n52Var.d;
                if (!n52Var.c0 && !n52Var.b1 && !w22Var.Q && n52Var.Z0 && n52Var.h1 == null && editTextBoldCursor.hasFocus() && n52Var.isShown()) {
                    w22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 4:
                if (!n52Var.c0 && n52Var.Z0 && n52Var.isShown()) {
                    n52Var.r0();
                    return;
                }
                return;
            case 5:
                if (!n52Var.c0) {
                    float f = n52Var.B0;
                    if (f < 1.0f && n52Var.A0 == null) {
                        sza szaVar = new sza(new pp4(f));
                        n52Var.A0 = szaVar;
                        tza tzaVar = new tza(1.0f);
                        tzaVar.a(0.55f);
                        tzaVar.b(65.0f);
                        szaVar.m = tzaVar;
                        n52Var.A0.f(0.001f);
                        n52Var.A0.b(new j30(n52Var, (byte) 3));
                        n52Var.A0.a(new yx0(n52Var, (byte) 5));
                        n52Var.A0.h();
                        return;
                    }
                    return;
                }
                return;
            default:
                n52Var.k1 = false;
                return;
        }
    }
}
