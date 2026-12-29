package defpackage;
public final class rg3 implements Runnable {
    public final byte a;
    public final xg3 b;
    public final InterruptedException c;

    public rg3(xg3 xg3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = xg3Var;
        this.c = interruptedException;
    }

    @Override
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        xg3 xg3Var = this.b;
        switch (b) {
            case 0:
                xg3Var.h.d(hef.a(interruptedException, -9223372036854775807L));
                return;
            default:
                xg3Var.h.d(new hef(interruptedException));
                return;
        }
    }
}
