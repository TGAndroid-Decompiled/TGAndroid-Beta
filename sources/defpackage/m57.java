package defpackage;
public final class m57 implements Runnable {
    public final byte a;
    public final d67 b;

    public m57(d67 d67Var, byte b) {
        this.a = b;
        this.b = d67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d67 d67Var = this.b;
        switch (b) {
            case 0:
                d67Var.m0(new m57(d67Var, (byte) 1));
                return;
            default:
                d67Var.p0();
                return;
        }
    }
}
