package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class d52 implements Runnable {
    public final byte a;
    public final o52 b;

    public d52(o52 o52Var, byte b) {
        this.a = b;
        this.b = o52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o52 o52Var = this.b;
        switch (b) {
            case 0:
                if (!o52Var.B0) {
                    o52Var.A0.setVisibility(4);
                    return;
                }
                return;
            case 1:
                o52Var.n0();
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = o52Var.h0;
                u22 u22Var = o52Var.d;
                if (!o52Var.W && !o52Var.Y0 && !u22Var.N && o52Var.W0 && o52Var.e1 == null && editTextBoldCursor.hasFocus() && o52Var.isShown()) {
                    u22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 3:
                if (!o52Var.W && o52Var.W0 && o52Var.isShown()) {
                    o52Var.r0();
                    return;
                }
                return;
            case 4:
                if (!o52Var.W) {
                    float f = o52Var.y0;
                    if (f < 1.0f && o52Var.x0 == null) {
                        l1b l1bVar = new l1b(new to4(f));
                        o52Var.x0 = l1bVar;
                        m1b m1bVar = new m1b(1.0f);
                        m1bVar.a(0.55f);
                        m1bVar.b(65.0f);
                        l1bVar.m = m1bVar;
                        o52Var.x0.f(0.001f);
                        o52Var.x0.b(new p20(o52Var, (byte) 3));
                        o52Var.x0.a(new mx0(o52Var, (byte) 5));
                        o52Var.x0.h();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                o52Var.h1 = false;
                return;
            default:
                if (o52Var.W0 && !o52Var.W) {
                    o52Var.q0();
                    if (o52Var.X0) {
                        o52Var.r0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
