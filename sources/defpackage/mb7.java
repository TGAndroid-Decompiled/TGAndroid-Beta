package defpackage;
public final class mb7 implements Runnable {
    public final byte a;
    public final sb7 b;
    public final kx8 c;

    public mb7(sb7 sb7Var, kx8 kx8Var, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = kx8Var;
    }

    @Override
    public final void run() {
        awd awdVar;
        byte b = this.a;
        kx8 kx8Var = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                sb7Var.p.I(sb7Var.f0(kx8Var));
                s90 s90Var = sb7Var.l;
                if (kx8Var.q().a(17)) {
                    awdVar = kx8Var.y0();
                } else {
                    awdVar = awd.a;
                }
                s90Var.w(awdVar);
                return;
            default:
                sb7Var.p.I(sb7Var.f0(kx8Var));
                return;
        }
    }
}
