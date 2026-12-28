package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class f52 implements Runnable {
    public final byte a;
    public final m52 b;

    public f52(m52 m52Var, byte b) {
        this.a = b;
        this.b = m52Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m52 m52Var = this.b;
        switch (b) {
            case 0:
                if (m52Var.Z0 && !m52Var.c0) {
                    m52Var.q0();
                    if (m52Var.a1) {
                        m52Var.r0();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (!m52Var.E0) {
                    m52Var.D0.setVisibility(4);
                    return;
                }
                return;
            case 2:
                m52Var.o0();
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = m52Var.k0;
                v22 v22Var = m52Var.d;
                if (!m52Var.c0 && !m52Var.b1 && !v22Var.Q && m52Var.Z0 && m52Var.h1 == null && editTextBoldCursor.hasFocus() && m52Var.isShown()) {
                    v22Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 4:
                if (!m52Var.c0 && m52Var.Z0 && m52Var.isShown()) {
                    m52Var.r0();
                    return;
                }
                return;
            case 5:
                if (!m52Var.c0) {
                    float f = m52Var.B0;
                    if (f < 1.0f && m52Var.A0 == null) {
                        xxa xxaVar = new xxa(new op4(f));
                        m52Var.A0 = xxaVar;
                        yxa yxaVar = new yxa(1.0f);
                        yxaVar.a(0.55f);
                        yxaVar.b(65.0f);
                        xxaVar.m = yxaVar;
                        m52Var.A0.f(0.001f);
                        m52Var.A0.b(new j30(m52Var, (byte) 3));
                        m52Var.A0.a(new yx0(m52Var, (byte) 5));
                        m52Var.A0.h();
                        return;
                    }
                    return;
                }
                return;
            default:
                m52Var.k1 = false;
                return;
        }
    }
}
