package defpackage;
public final class ia7 implements Runnable {
    public final byte a;
    public final na7 b;
    public final cw8 c;

    public ia7(na7 na7Var, cw8 cw8Var, byte b) {
        this.a = b;
        this.b = na7Var;
        this.c = cw8Var;
    }

    @Override
    public final void run() {
        uac uacVar;
        byte b = this.a;
        cw8 cw8Var = this.c;
        na7 na7Var = this.b;
        switch (b) {
            case 0:
                na7Var.p.V(na7Var.f0(cw8Var));
                u80 u80Var = na7Var.l;
                if (cw8Var.q().a(17)) {
                    uacVar = cw8Var.y0();
                } else {
                    uacVar = uac.a;
                }
                u80Var.w(uacVar);
                return;
            default:
                na7Var.p.V(na7Var.f0(cw8Var));
                return;
        }
    }
}
