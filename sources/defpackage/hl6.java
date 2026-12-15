package defpackage;
public final class hl6 implements Runnable {
    public final byte a = 1;
    public final ko6 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public hl6(ko6 ko6Var, int i, boolean z, boolean z2) {
        this.b = ko6Var;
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
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.N1(z3, z2, z);
                return;
            default:
                boolean z4 = ko6Var.K;
                ko6Var.K = z3;
                ko6Var.N1(z2, z, true);
                ko6Var.K = z4;
                return;
        }
    }

    public hl6(ko6 ko6Var, boolean z, boolean z2, boolean z3) {
        this.b = ko6Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
