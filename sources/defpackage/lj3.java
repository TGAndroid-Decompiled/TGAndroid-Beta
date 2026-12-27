package defpackage;
public final class lj3 implements Runnable {
    public final byte a;
    public final rj3 b;
    public final InterruptedException c;

    public lj3(rj3 rj3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = rj3Var;
        this.c = interruptedException;
    }

    @Override
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        rj3 rj3Var = this.b;
        switch (b) {
            case 0:
                rj3Var.h.c(ake.a(interruptedException, -9223372036854775807L));
                return;
            default:
                rj3Var.h.c(new ake(interruptedException));
                return;
        }
    }
}
