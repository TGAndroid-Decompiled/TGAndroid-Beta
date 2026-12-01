package defpackage;
public final class c17 implements Runnable {
    public final byte a;
    public final t17 b;

    public c17(t17 t17Var, byte b) {
        this.a = b;
        this.b = t17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.m0(new c17(t17Var, (byte) 1));
                return;
            default:
                t17Var.p0();
                return;
        }
    }
}
