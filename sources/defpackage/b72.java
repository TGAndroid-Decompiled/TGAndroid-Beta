package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class b72 implements Runnable {
    public final byte a;
    public final m72 b;

    public b72(m72 m72Var, byte b) {
        this.a = b;
        this.b = m72Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m72 m72Var = this.b;
        switch (b) {
            case 0:
                if (!m72Var.E0) {
                    m72Var.D0.setVisibility(4);
                    return;
                }
                return;
            case 1:
                m72Var.o0();
                return;
            case 2:
                EditTextBoldCursor editTextBoldCursor = m72Var.k0;
                t42 t42Var = m72Var.d;
                if (!m72Var.c0 && !m72Var.b1 && !t42Var.Q && m72Var.Z0 && m72Var.h1 == null && editTextBoldCursor.hasFocus() && m72Var.isShown()) {
                    t42Var.v(editTextBoldCursor);
                    return;
                }
                return;
            case 3:
                if (!m72Var.c0 && m72Var.Z0 && m72Var.isShown()) {
                    m72Var.r0();
                    return;
                }
                return;
            case 4:
                if (!m72Var.c0) {
                    float f = m72Var.B0;
                    if (f < 1.0f && m72Var.A0 == null) {
                        z8b z8bVar = new z8b(new mt4(f));
                        m72Var.A0 = z8bVar;
                        a9b a9bVar = new a9b(1.0f);
                        a9bVar.a(0.55f);
                        a9bVar.b(65.0f);
                        z8bVar.m = a9bVar;
                        m72Var.A0.f(0.001f);
                        m72Var.A0.b(new y30(m72Var, (byte) 3));
                        m72Var.A0.a(new yy0(m72Var, (byte) 5));
                        m72Var.A0.h();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                m72Var.k1 = false;
                return;
            default:
                if (m72Var.Z0 && !m72Var.c0) {
                    m72Var.q0();
                    if (m72Var.a1) {
                        m72Var.r0();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
