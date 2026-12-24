package defpackage;
public final class eb2 implements Runnable {
    public final byte a;
    public final v04 b;

    public eb2(v04 v04Var, byte b) {
        this.a = b;
        this.b = v04Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v04 v04Var = this.b;
        switch (b) {
            case 0:
                u04 u04Var = v04Var.d;
                u04Var.requestFocus();
                cn.I3(u04Var);
                return;
            default:
                cn.x1(v04Var.d);
                return;
        }
    }
}
