package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class b52 implements Runnable {
    public final byte a;
    public final i52 b;

    public b52(i52 i52Var, byte b) {
        this.a = b;
        this.b = i52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i52 i52Var = this.b;
        switch (b) {
            case 0:
                i52Var.Z();
                return;
            case 1:
                EditTextBoldCursor editTextBoldCursor = i52Var.T;
                if (!i52Var.L && !i52Var.O0 && !i52Var.b.J && i52Var.M0 && i52Var.U0 == null && editTextBoldCursor.hasFocus() && i52Var.isShown()) {
                    hm.E3(editTextBoldCursor);
                    return;
                }
                return;
            case 2:
                if (!i52Var.L && i52Var.M0 && i52Var.isShown()) {
                    i52Var.c0();
                    return;
                }
                return;
            case 3:
                if (!i52Var.L) {
                    float f = i52Var.n0;
                    if (f < 1.0f && i52Var.m0 == null) {
                        qsa qsaVar = new qsa(new bm4(f));
                        i52Var.m0 = qsaVar;
                        rsa rsaVar = new rsa(1.0f);
                        rsaVar.a(0.55f);
                        rsaVar.b(65.0f);
                        qsaVar.m = rsaVar;
                        i52Var.m0.f(0.001f);
                        i52Var.m0.b(new h20(i52Var, (byte) 4));
                        i52Var.m0.a(new hx0(i52Var, (byte) 4));
                        i52Var.m0.h();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                if (i52Var.M0 && !i52Var.L) {
                    i52Var.b0();
                    if (i52Var.N0) {
                        i52Var.c0();
                        return;
                    }
                    return;
                }
                return;
            default:
                if (!i52Var.q0) {
                    i52Var.p0.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
