package defpackage;
public final class o25 implements Runnable {
    public final byte a;
    public final xz3 b;
    public final int c;

    public o25(xz3 xz3Var, int i, byte b) {
        this.a = b;
        this.b = xz3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        xz3 xz3Var = this.b;
        switch (b) {
            case 0:
                nz6 nz6Var = ((q25) ((vn3) xz3Var.f).d).d;
                if (nz6Var != null) {
                    nz6Var.j(i);
                    return;
                }
                return;
            default:
                nz6 nz6Var2 = ((q25) ((vn3) xz3Var.f).d).d;
                if (nz6Var2 != null) {
                    nz6Var2.k(i);
                    return;
                }
                return;
        }
    }
}
