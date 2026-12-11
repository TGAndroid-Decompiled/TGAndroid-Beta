package defpackage;
public final class u48 implements Runnable {
    public final byte a;
    public final x48 b;
    public final ny c;

    public u48(x48 x48Var, ny nyVar, byte b) {
        this.a = b;
        this.b = x48Var;
        this.c = nyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ny nyVar = this.c;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.p(nyVar, true);
                return;
            default:
                x48Var.f.f(new u48(x48Var, nyVar, (byte) 0));
                return;
        }
    }
}
