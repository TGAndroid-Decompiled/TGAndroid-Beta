package defpackage;
public final class m47 implements Runnable {
    public final byte a;
    public final r47 b;
    public final fp8 c;

    public m47(r47 r47Var, fp8 fp8Var, byte b) {
        this.a = b;
        this.b = r47Var;
        this.c = fp8Var;
    }

    @Override
    public final void run() {
        a2c a2cVar;
        byte b = this.a;
        fp8 fp8Var = this.c;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                r47Var.p.S(r47Var.f0(fp8Var));
                j80 j80Var = r47Var.l;
                if (fp8Var.q().a(17)) {
                    a2cVar = fp8Var.y0();
                } else {
                    a2cVar = a2c.a;
                }
                j80Var.w(a2cVar);
                return;
            default:
                r47Var.p.S(r47Var.f0(fp8Var));
                return;
        }
    }
}
