package defpackage;
public final class e69 implements Runnable {
    public final byte a;
    public final h69 b;
    public final int c;

    public e69(h69 h69Var, int i, byte b) {
        this.a = b;
        this.b = h69Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h69 h69Var = this.b;
        switch (b) {
            case 0:
                h69Var.b.f(i, h69Var.d.i(i));
                return;
            default:
                h69Var.b.f(i, h69Var.d.i(i));
                return;
        }
    }
}
