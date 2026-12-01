package defpackage;
public final class sz8 implements Runnable {
    public final byte a;
    public final vz8 b;
    public final int c;

    public sz8(vz8 vz8Var, int i, byte b) {
        this.a = b;
        this.b = vz8Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vz8 vz8Var = this.b;
        switch (b) {
            case 0:
                vz8Var.b.e(i, vz8Var.d.i(i));
                return;
            default:
                vz8Var.b.e(i, vz8Var.d.i(i));
                return;
        }
    }
}
