package defpackage;
public final class gy4 implements Runnable {
    public final byte a;
    public final jy4 b;

    public gy4(jy4 jy4Var, byte b) {
        this.a = b;
        this.b = jy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy4 jy4Var = this.b;
        switch (b) {
            case 0:
                jy4Var.dismiss();
                return;
            default:
                jy4Var.z0();
                return;
        }
    }
}
