package defpackage;
public final class ew7 implements Runnable {
    public final byte a;
    public final pw7 b;
    public final long c;
    public final long d;

    public ew7(pw7 pw7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = pw7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        pw7 pw7Var = this.b;
        switch (b) {
            case 0:
                pw7Var.G = j2;
                pw7Var.H = j;
                return;
            default:
                pw7Var.i(j2, j);
                return;
        }
    }
}
