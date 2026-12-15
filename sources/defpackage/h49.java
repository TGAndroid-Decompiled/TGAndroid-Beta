package defpackage;
public final class h49 implements Runnable {
    public final byte a;
    public final l49 b;
    public final int c;

    public h49(l49 l49Var, int i, byte b) {
        this.a = b;
        this.b = l49Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                l49Var.b.f(i, l49Var.d.i(i));
                return;
            default:
                l49Var.b.f(i, l49Var.d.i(i));
                return;
        }
    }
}
