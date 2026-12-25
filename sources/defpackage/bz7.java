package defpackage;
public final class bz7 implements Runnable {
    public final byte a;
    public final hz7 b;

    public bz7(hz7 hz7Var, byte b) {
        this.a = b;
        this.b = hz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hz7 hz7Var = this.b;
        switch (b) {
            case 0:
                cn.x1(hz7Var.k1);
                return;
            default:
                cn.I3(hz7Var.l1.getEditText());
                return;
        }
    }
}
