package defpackage;
public final class eb2 implements Runnable {
    public final byte a;
    public final ob2 b;

    public eb2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                ob2 ob2Var2 = this.b;
                ob2Var2.W(true, 2147483646, 0, 0L, false);
                qj7 qj7Var = ob2Var2.o0;
                if (qj7Var != null) {
                    qj7Var.f(false);
                    ob2Var2.o0 = null;
                    return;
                }
                return;
            case 1:
                ob2 ob2Var3 = this.b;
                ob2Var3.W(false, 0, 0, 0L, false);
                qj7 qj7Var2 = ob2Var3.o0;
                if (qj7Var2 != null) {
                    qj7Var2.f(true);
                    ob2Var3.o0 = null;
                    return;
                }
                return;
            case 2:
                if (!yuc.h(ob2Var.M).p()) {
                    new a19(ob2Var.d.n1, ob2Var.getContext(), ob2Var.M, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (ob2Var.d0 && ob2Var.f0 == null && ob2Var.g0 == 0) {
                    ob2Var.p0();
                    return;
                }
                return;
            case 4:
                fz9 fz9Var = ob2Var.O;
                if (fz9Var != null) {
                    fz9Var.setSendEnabled(ob2Var.N.R3());
                    return;
                }
                return;
            default:
                ob2Var.y0();
                return;
        }
    }
}
