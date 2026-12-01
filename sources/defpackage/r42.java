package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class r42 implements Runnable {
    public final byte a;
    public final c52 b;

    public r42(c52 c52Var, byte b) {
        this.a = b;
        this.b = c52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c52 c52Var = this.b;
        switch (b) {
            case 0:
                if (!c52Var.B0) {
                    c52Var.A0.setVisibility(4);
                    return;
                }
                return;
            case 1:
                c52Var.n0();
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = c52Var.h0;
                j22 j22Var = c52Var.d;
                if (!c52Var.W && !c52Var.Y0 && !j22Var.N && c52Var.W0 && c52Var.e1 == null && editTextBoldCursor.hasFocus() && c52Var.isShown()) {
                    j22Var.w(editTextBoldCursor);
                    return;
                }
                return;
            case 3:
                if (!c52Var.W && c52Var.W0 && c52Var.isShown()) {
                    c52Var.q0();
                    return;
                }
                return;
            case 4:
                if (!c52Var.W) {
                    float f = c52Var.y0;
                    if (f < 1.0f && c52Var.x0 == null) {
                        uua uuaVar = new uua(new vm4(f));
                        c52Var.x0 = uuaVar;
                        vua vuaVar = new vua(1.0f);
                        vuaVar.a(0.55f);
                        vuaVar.b(65.0f);
                        uuaVar.m = vuaVar;
                        c52Var.x0.f(0.001f);
                        c52Var.x0.b(new s10(c52Var, (byte) 3));
                        c52Var.x0.a(new tw0(c52Var, (byte) 5));
                        c52Var.x0.h();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                c52Var.h1 = false;
                return;
            default:
                if (c52Var.W0 && !c52Var.W) {
                    c52Var.p0();
                    if (c52Var.X0) {
                        c52Var.q0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
