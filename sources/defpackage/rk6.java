package defpackage;
public final class rk6 implements Runnable {
    public final byte a;
    public final yk6 b;
    public final int c;

    public rk6(yk6 yk6Var, int i, byte b) {
        this.a = b;
        this.b = yk6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new rk6(yk6Var, i, (byte) 1));
                return;
            case 1:
                yk6Var.z(i);
                return;
            default:
                yk6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
