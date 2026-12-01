package defpackage;
public final class m82 implements Runnable {
    public final byte a;
    public final w82 b;

    public m82(w82 w82Var, byte b) {
        this.a = b;
        this.b = w82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w82 w82Var = this.b;
        switch (b) {
            case 0:
                w82 w82Var2 = this.b;
                w82Var2.W(true, 2147483646, 0, 0L, false);
                z97 z97Var = w82Var2.l0;
                if (z97Var != null) {
                    z97Var.f(false);
                    w82Var2.l0 = null;
                    return;
                }
                return;
            case 1:
                w82 w82Var3 = this.b;
                w82Var3.W(false, 0, 0, 0L, false);
                z97 z97Var2 = w82Var3.l0;
                if (z97Var2 != null) {
                    z97Var2.f(true);
                    w82Var3.l0 = null;
                    return;
                }
                return;
            case 2:
                if (!yfc.h(w82Var.J).p()) {
                    new kp8(w82Var.d.k1, w82Var.getContext(), w82Var.J, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (w82Var.a0 && w82Var.c0 == null && w82Var.d0 == 0) {
                    w82Var.p0();
                    return;
                }
                return;
            case 4:
                jn9 jn9Var = w82Var.L;
                if (jn9Var != null) {
                    jn9Var.setSendEnabled(w82Var.K.O3());
                    return;
                }
                return;
            default:
                w82Var.x0();
                return;
        }
    }
}
