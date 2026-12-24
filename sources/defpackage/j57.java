package defpackage;
public final class j57 implements Runnable {
    public final byte a;
    public final z57 b;

    public j57(z57 z57Var, byte b) {
        this.a = b;
        this.b = z57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                z57Var.m0(new j57(z57Var, (byte) 1));
                return;
            default:
                z57Var.p0();
                return;
        }
    }
}
