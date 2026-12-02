package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class e52 implements Runnable {
    public final byte a;
    public final p52 b;

    public e52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                if (!p52Var.B0) {
                    p52Var.A0.setVisibility(4);
                    return;
                }
                return;
            case 1:
                p52Var.n0();
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = p52Var.h0;
                w22 w22Var = p52Var.d;
                if (!p52Var.W && !p52Var.Y0 && !w22Var.N && p52Var.W0 && p52Var.e1 == null && editTextBoldCursor.hasFocus() && p52Var.isShown()) {
                    w22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 3:
                if (!p52Var.W && p52Var.W0 && p52Var.isShown()) {
                    p52Var.q0();
                    return;
                }
                return;
            case 4:
                if (!p52Var.W) {
                    float f = p52Var.y0;
                    if (f < 1.0f && p52Var.x0 == null) {
                        nva nvaVar = new nva(new pn4(f));
                        p52Var.x0 = nvaVar;
                        ova ovaVar = new ova(1.0f);
                        ovaVar.a(0.55f);
                        ovaVar.b(65.0f);
                        nvaVar.m = ovaVar;
                        p52Var.x0.f(0.001f);
                        p52Var.x0.b(new f20(p52Var, (byte) 3));
                        p52Var.x0.a(new fx0(p52Var, (byte) 5));
                        p52Var.x0.h();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                p52Var.h1 = false;
                return;
            default:
                if (p52Var.W0 && !p52Var.W) {
                    p52Var.p0();
                    if (p52Var.X0) {
                        p52Var.q0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
