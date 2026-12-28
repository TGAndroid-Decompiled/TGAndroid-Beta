package defpackage;
public final class mcf implements Runnable {
    public final byte a = 0;
    public final cj9 b;
    public final long c;
    public final int d;

    public mcf(cj9 cj9Var, int i, long j) {
        this.b = cj9Var;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        cj9 cj9Var = this.b;
        switch (b) {
            case 0:
                String str = t7f.a;
                ic3 ic3Var = ((y94) ((pcf) cj9Var.c)).a.s;
                al R = ic3Var.R((a67) ic3Var.d.e);
                ic3Var.V(R, 1018, new ec3(R, i, j));
                return;
            default:
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) ((pcf) cj9Var.c)).a.s;
                al R2 = ic3Var2.R((a67) ic3Var2.d.e);
                ic3Var2.V(R2, 1021, new ec3(R2, j, i));
                return;
        }
    }

    public mcf(cj9 cj9Var, long j, int i) {
        this.b = cj9Var;
        this.c = j;
        this.d = i;
    }
}
