package defpackage;
public final class uj3 implements Runnable {
    public final byte a;
    public final ak3 b;
    public final InterruptedException c;

    public uj3(ak3 ak3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = ak3Var;
        this.c = interruptedException;
    }

    @Override
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        ak3 ak3Var = this.b;
        switch (b) {
            case 0:
                ak3Var.h.c(v0d.a(interruptedException, -9223372036854775807L));
                return;
            default:
                ak3Var.h.c(new v0d(interruptedException));
                return;
        }
    }
}
