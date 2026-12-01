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
                aa7 aa7Var = w82Var2.l0;
                if (aa7Var != null) {
                    aa7Var.f(false);
                    w82Var2.l0 = null;
                    return;
                }
                return;
            case 1:
                w82 w82Var3 = this.b;
                w82Var3.W(false, 0, 0, 0L, false);
                aa7 aa7Var2 = w82Var3.l0;
                if (aa7Var2 != null) {
                    aa7Var2.f(true);
                    w82Var3.l0 = null;
                    return;
                }
                return;
            case 2:
                if (!bgc.h(w82Var.J).p()) {
                    new np8(w82Var.d.k1, w82Var.getContext(), w82Var.J, 43, true).show();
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
                mn9 mn9Var = w82Var.L;
                if (mn9Var != null) {
                    mn9Var.setSendEnabled(w82Var.K.O3());
                    return;
                }
                return;
            default:
                w82Var.x0();
                return;
        }
    }
}
