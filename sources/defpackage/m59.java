package defpackage;
public final class m59 implements Runnable {
    public final byte a;
    public final p59 b;
    public final int c;

    public m59(p59 p59Var, int i, byte b) {
        this.a = b;
        this.b = p59Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p59 p59Var = this.b;
        switch (b) {
            case 0:
                p59Var.b.f(i, p59Var.d.i(i));
                return;
            default:
                p59Var.b.f(i, p59Var.d.i(i));
                return;
        }
    }
}
