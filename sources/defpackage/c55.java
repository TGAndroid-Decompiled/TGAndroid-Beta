package defpackage;
public final class c55 implements Runnable {
    public final byte a;
    public final b14 b;
    public final int c;

    public c55(b14 b14Var, int i, byte b) {
        this.a = b;
        this.b = b14Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b14 b14Var = this.b;
        switch (b) {
            case 0:
                b27 b27Var = ((e55) ((xo3) b14Var.f).d).d;
                if (b27Var != null) {
                    b27Var.j(i);
                    return;
                }
                return;
            default:
                b27 b27Var2 = ((e55) ((xo3) b14Var.f).d).d;
                if (b27Var2 != null) {
                    b27Var2.k(i);
                    return;
                }
                return;
        }
    }
}
