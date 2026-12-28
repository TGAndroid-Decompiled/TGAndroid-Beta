package defpackage;
public final class qg3 implements Runnable {
    public final byte a;
    public final wg3 b;
    public final InterruptedException c;

    public qg3(wg3 wg3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = wg3Var;
        this.c = interruptedException;
    }

    @Override
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        wg3 wg3Var = this.b;
        switch (b) {
            case 0:
                wg3Var.h.d(laf.a(interruptedException, -9223372036854775807L));
                return;
            default:
                wg3Var.h.d(new laf(interruptedException));
                return;
        }
    }
}
