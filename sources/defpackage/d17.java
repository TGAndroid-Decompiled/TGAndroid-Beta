package defpackage;
public final class d17 implements Runnable {
    public final byte a;
    public final u17 b;

    public d17(u17 u17Var, byte b) {
        this.a = b;
        this.b = u17Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                u17Var.m0(new d17(u17Var, (byte) 1));
                return;
            default:
                u17Var.p0();
                return;
        }
    }
}
