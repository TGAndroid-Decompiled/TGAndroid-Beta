package defpackage;
public final class ir0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public ir0(long j, long j2, long j3, la2 la2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = la2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                kr0 kr0Var = (kr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                kr0Var.c(j2, j3, j, true);
                iaf.c(kr0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                l81.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                l81.m0 = valueOf;
                ((la2) obj).a(l81.l0, valueOf);
                return;
        }
    }

    public ir0(kr0 kr0Var, long j, long j2, long j3) {
        this.e = kr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
