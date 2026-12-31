package defpackage;
public final class g09 implements Runnable {
    public final byte a;
    public final j09 b;
    public final int c;

    public g09(j09 j09Var, int i, byte b) {
        this.a = b;
        this.b = j09Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        j09 j09Var = this.b;
        switch (b) {
            case 0:
                j09Var.b.f(i, j09Var.d.i(i));
                return;
            default:
                j09Var.b.f(i, j09Var.d.i(i));
                return;
        }
    }
}
