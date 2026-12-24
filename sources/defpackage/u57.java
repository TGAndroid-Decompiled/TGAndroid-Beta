package defpackage;
public final class u57 implements Runnable {
    public final byte a;
    public final z57 b;
    public final br8 c;

    public u57(z57 z57Var, br8 br8Var, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = br8Var;
    }

    @Override
    public final void run() {
        y4c y4cVar;
        byte b = this.a;
        br8 br8Var = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                z57Var.p.X(z57Var.f0(br8Var));
                j80 j80Var = z57Var.l;
                if (br8Var.q().a(17)) {
                    y4cVar = br8Var.y0();
                } else {
                    y4cVar = y4c.a;
                }
                j80Var.w(y4cVar);
                return;
            default:
                z57Var.p.X(z57Var.f0(br8Var));
                return;
        }
    }
}
