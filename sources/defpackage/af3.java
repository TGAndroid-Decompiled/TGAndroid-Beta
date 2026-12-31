package defpackage;
public final class af3 implements Runnable {
    public final byte a;
    public final gf3 b;
    public final InterruptedException c;

    public af3(gf3 gf3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = gf3Var;
        this.c = interruptedException;
    }

    @Override
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        gf3 gf3Var = this.b;
        switch (b) {
            case 0:
                gf3Var.h.d(kmf.a(interruptedException, -9223372036854775807L));
                return;
            default:
                gf3Var.h.d(new kmf(interruptedException));
                return;
        }
    }
}
