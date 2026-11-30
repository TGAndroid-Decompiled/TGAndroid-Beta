package defpackage;
public final class sf6 implements Runnable {
    public final byte a = 1;
    public final vi6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public sf6(vi6 vi6Var, int i, boolean z, boolean z2) {
        this.b = vi6Var;
        this.c = i;
        this.d = z;
        this.e = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.e;
        boolean z2 = this.d;
        boolean z3 = this.c;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                vi6Var.K1(z3, z2, z);
                return;
            default:
                boolean z4 = vi6Var.K;
                vi6Var.K = z3;
                vi6Var.K1(z2, z, true);
                vi6Var.K = z4;
                return;
        }
    }

    public sf6(vi6 vi6Var, boolean z, boolean z2, boolean z3) {
        this.b = vi6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
