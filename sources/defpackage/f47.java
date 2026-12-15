package defpackage;
public final class f47 implements Runnable {
    public final byte a;
    public final v47 b;

    public f47(v47 v47Var, byte b) {
        this.a = b;
        this.b = v47Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.m0(new f47(v47Var, (byte) 1));
                return;
            default:
                v47Var.p0();
                return;
        }
    }
}
