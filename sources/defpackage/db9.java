package defpackage;
public final class db9 implements Runnable {
    public final byte a;
    public final gb9 b;
    public final int c;

    public db9(gb9 gb9Var, int i, byte b) {
        this.a = b;
        this.b = gb9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gb9 gb9Var = this.b;
        switch (b) {
            case 0:
                gb9Var.b.f(i, gb9Var.d.i(i));
                return;
            default:
                gb9Var.b.f(i, gb9Var.d.i(i));
                return;
        }
    }
}
