package defpackage;
public final class h27 implements Runnable {
    public final byte a;
    public final y27 b;

    public h27(y27 y27Var, byte b) {
        this.a = b;
        this.b = y27Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                y27Var.m0(new h27(y27Var, (byte) 1));
                return;
            default:
                y27Var.p0();
                return;
        }
    }
}
