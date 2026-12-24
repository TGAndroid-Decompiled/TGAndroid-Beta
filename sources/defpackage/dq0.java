package defpackage;
public final class dq0 implements Runnable {
    public final byte a;
    public final sq0 b;

    public dq0(sq0 sq0Var, byte b) {
        this.a = b;
        this.b = sq0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sq0 sq0Var = this.b;
        switch (b) {
            case 0:
                sq0Var.a(null);
                return;
            default:
                cn.g3(new dq0(sq0Var, (byte) 0));
                return;
        }
    }
}
