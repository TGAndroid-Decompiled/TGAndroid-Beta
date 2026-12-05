package defpackage;
public final class pa7 implements Runnable {
    public final byte a;
    public final eb7 b;

    public pa7(eb7 eb7Var, byte b) {
        this.a = b;
        this.b = eb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                eb7Var.l();
                return;
            case 1:
                eb7Var.getClass();
                rwa.f(false);
                rwa rwaVar = eb7Var.i0;
                if (rwaVar != null) {
                    rwaVar.b(eb7Var.F);
                }
                pl.e3(new pa7(eb7Var, (byte) 0));
                return;
            case 2:
                rwa.f(false);
                rwa rwaVar2 = eb7Var.i0;
                if (rwaVar2 != null) {
                    rwaVar2.b(eb7Var.F);
                }
                pl.e3(new pa7(eb7Var, (byte) 3));
                return;
            default:
                eb7Var.k();
                return;
        }
    }
}
