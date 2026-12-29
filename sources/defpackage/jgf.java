package defpackage;
public final class jgf implements Runnable {
    public final byte a = 0;
    public final uk9 b;
    public final long c;
    public final int d;

    public jgf(uk9 uk9Var, int i, long j) {
        this.b = uk9Var;
        this.d = i;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        uk9 uk9Var = this.b;
        switch (b) {
            case 0:
                String str = lbf.a;
                jc3 jc3Var = ((z94) ((lgf) uk9Var.c)).a.s;
                al R = jc3Var.R((h77) jc3Var.d.e);
                jc3Var.V(R, 1018, new fc3(R, i, j));
                return;
            default:
                String str2 = lbf.a;
                jc3 jc3Var2 = ((z94) ((lgf) uk9Var.c)).a.s;
                al R2 = jc3Var2.R((h77) jc3Var2.d.e);
                jc3Var2.V(R2, 1021, new fc3(R2, j, i));
                return;
        }
    }

    public jgf(uk9 uk9Var, long j, int i) {
        this.b = uk9Var;
        this.c = j;
        this.d = i;
    }
}
