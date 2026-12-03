package defpackage;
public final class mk6 implements Runnable {
    public final byte a;
    public final uk6 b;
    public final int c;

    public mk6(uk6 uk6Var, int i, byte b) {
        this.a = b;
        this.b = uk6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new mk6(uk6Var, i, (byte) 1));
                return;
            case 1:
                uk6Var.z(i);
                return;
            default:
                uk6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
