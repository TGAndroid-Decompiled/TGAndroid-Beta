package defpackage;
public final class qc9 implements Runnable {
    public final byte a;
    public final tc9 b;
    public final int c;

    public qc9(tc9 tc9Var, int i, byte b) {
        this.a = b;
        this.b = tc9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tc9 tc9Var = this.b;
        switch (b) {
            case 0:
                tc9Var.b.f(i, tc9Var.d.i(i));
                return;
            default:
                tc9Var.b.f(i, tc9Var.d.i(i));
                return;
        }
    }
}
