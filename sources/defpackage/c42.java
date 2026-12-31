package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class c42 implements Runnable {
    public final byte a;
    public final j42 b;

    public c42(j42 j42Var, byte b) {
        this.a = b;
        this.b = j42Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j42 j42Var = this.b;
        switch (b) {
            case 0:
                if (j42Var.Z0 && !j42Var.c0) {
                    j42Var.p0();
                    if (j42Var.a1) {
                        j42Var.q0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (!j42Var.E0) {
                    j42Var.D0.setVisibility(4);
                    return;
                }
                return;
            case 2:
                j42Var.n0();
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = j42Var.k0;
                s12 s12Var = j42Var.d;
                if (!j42Var.c0 && !j42Var.b1 && !s12Var.Q && j42Var.Z0 && j42Var.h1 == null && editTextBoldCursor.hasFocus() && j42Var.isShown()) {
                    s12Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 4:
                if (!j42Var.c0 && j42Var.Z0 && j42Var.isShown()) {
                    j42Var.q0();
                    return;
                }
                return;
            case 5:
                if (!j42Var.c0) {
                    float f = j42Var.B0;
                    if (f < 1.0f && j42Var.A0 == null) {
                        ata ataVar = new ata(new dn4(f));
                        j42Var.A0 = ataVar;
                        bta btaVar = new bta(1.0f);
                        btaVar.a(0.55f);
                        btaVar.b(65.0f);
                        ataVar.m = btaVar;
                        j42Var.A0.f(0.001f);
                        j42Var.A0.b(new e30(j42Var, (byte) 3));
                        j42Var.A0.a(new nx0(j42Var, (byte) 5));
                        j42Var.A0.h();
                        return;
                    }
                    return;
                }
                return;
            default:
                j42Var.k1 = false;
                return;
        }
    }
}
