package defpackage;
public final class qi3 implements Runnable {
    public final byte a;
    public final wi3 b;
    public final InterruptedException c;

    public qi3(wi3 wi3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = wi3Var;
        this.c = interruptedException;
    }

    @Override
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        wi3 wi3Var = this.b;
        switch (b) {
            case 0:
                wi3Var.h.c(kyc.a(interruptedException, -9223372036854775807L));
                return;
            default:
                wi3Var.h.c(new kyc(interruptedException));
                return;
        }
    }
}
