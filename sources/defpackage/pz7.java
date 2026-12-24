package defpackage;
public final class pz7 implements Runnable {
    public final byte a;
    public final vz7 b;

    public pz7(vz7 vz7Var, byte b) {
        this.a = b;
        this.b = vz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vz7 vz7Var = this.b;
        switch (b) {
            case 0:
                cn.x1(vz7Var.k1);
                return;
            default:
                cn.I3(vz7Var.l1.getEditText());
                return;
        }
    }
}
