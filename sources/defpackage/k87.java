package defpackage;
public final class k87 implements Runnable {
    public final byte a;
    public final z87 b;

    public k87(z87 z87Var, byte b) {
        this.a = b;
        this.b = z87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z87 z87Var = this.b;
        switch (b) {
            case 0:
                z87Var.l();
                return;
            case 1:
                z87Var.getClass();
                gta.f(false);
                gta gtaVar = z87Var.i0;
                if (gtaVar != null) {
                    gtaVar.b(z87Var.F);
                }
                hl.d3(new k87(z87Var, (byte) 0));
                return;
            case 2:
                gta.f(false);
                gta gtaVar2 = z87Var.i0;
                if (gtaVar2 != null) {
                    gtaVar2.b(z87Var.F);
                }
                hl.d3(new k87(z87Var, (byte) 3));
                return;
            default:
                z87Var.k();
                return;
        }
    }
}
