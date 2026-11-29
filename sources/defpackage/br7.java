package defpackage;
public final class br7 implements Runnable {
    public final byte a;
    public final nr7 b;
    public final long c;
    public final long d;

    public br7(nr7 nr7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = nr7Var;
        this.c = j;
        this.d = j2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        nr7 nr7Var = this.b;
        switch (b) {
            case 0:
                nr7Var.G = j2;
                nr7Var.H = j;
                return;
            default:
                nr7Var.i(j2, j);
                return;
        }
    }
}
