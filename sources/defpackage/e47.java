package defpackage;
public final class e47 implements Runnable {
    public final byte a;
    public final u47 b;

    public e47(u47 u47Var, byte b) {
        this.a = b;
        this.b = u47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u47 u47Var = this.b;
        switch (b) {
            case 0:
                u47Var.m0(new e47(u47Var, (byte) 1));
                return;
            default:
                u47Var.p0();
                return;
        }
    }
}
