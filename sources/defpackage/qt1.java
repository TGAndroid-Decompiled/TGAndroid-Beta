package defpackage;
public final class qt1 implements Runnable {
    public final byte a;
    public final rt1 b;

    public qt1(rt1 rt1Var, byte b) {
        this.a = b;
        this.b = rt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rt1 rt1Var = this.b;
        switch (b) {
            case 0:
                ws1 ws1Var = rt1Var.I.a0;
                if (ws1Var != null) {
                    ws1Var.n1();
                    return;
                }
                return;
            default:
                ws1 ws1Var2 = rt1Var.I.a0;
                if (ws1Var2 != null) {
                    ws1Var2.U0 = false;
                    tz1 tz1Var = ws1Var2.V0;
                    if (tz1Var != null) {
                        tz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
