package defpackage;
public final class l49 implements Runnable {
    public final byte a;
    public final o49 b;
    public final int c;

    public l49(o49 o49Var, int i, byte b) {
        this.a = b;
        this.b = o49Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o49 o49Var = this.b;
        switch (b) {
            case 0:
                o49Var.b.f(i, o49Var.d.i(i));
                return;
            default:
                o49Var.b.f(i, o49Var.d.i(i));
                return;
        }
    }
}
