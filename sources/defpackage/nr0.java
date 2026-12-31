package defpackage;
public final class nr0 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final long c;
    public final long d;
    public final Object e;

    public nr0(long j, long j2, long j3, z82 z82Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = z82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                pr0 pr0Var = (pr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                pr0Var.c(j2, j3, j, true);
                i9i.c(pr0Var.currentAccount, j3);
                return;
            default:
                long j4 = this.b;
                long j5 = this.c;
                h81.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                h81.p0 = valueOf;
                ((z82) obj).a(h81.o0, valueOf);
                return;
        }
    }

    public nr0(pr0 pr0Var, long j, long j2, long j3) {
        this.e = pr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
