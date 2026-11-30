package defpackage;
public final class e07 implements Runnable {
    public final byte a;
    public final v07 b;

    public e07(v07 v07Var, byte b) {
        this.a = b;
        this.b = v07Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v07 v07Var = this.b;
        switch (b) {
            case 0:
                v07Var.m0(new e07(v07Var, (byte) 1));
                return;
            default:
                v07Var.p0();
                return;
        }
    }
}
