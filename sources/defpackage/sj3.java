package defpackage;
public final class sj3 implements Runnable {
    public final byte a;
    public final yj3 b;
    public final InterruptedException c;

    public sj3(yj3 yj3Var, InterruptedException interruptedException, byte b) {
        this.a = b;
        this.b = yj3Var;
        this.c = interruptedException;
    }

    @Override
    public final void run() {
        byte b = this.a;
        InterruptedException interruptedException = this.c;
        yj3 yj3Var = this.b;
        switch (b) {
            case 0:
                yj3Var.h.c(jzc.a(interruptedException, -9223372036854775807L));
                return;
            default:
                yj3Var.h.c(new jzc(interruptedException));
                return;
        }
    }
}
