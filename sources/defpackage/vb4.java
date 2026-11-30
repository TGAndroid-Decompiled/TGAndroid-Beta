package defpackage;
public final class vb4 implements Runnable {
    public final byte a;
    public final dc4 b;
    public final int c;

    public vb4(dc4 dc4Var, int i, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                rc4 rc4Var = dc4Var.g0;
                if (rc4Var != null) {
                    rc4Var.b(dc4Var, i);
                }
                dc4Var.g();
                return;
            case 1:
                dc4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                dc4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                dc4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
