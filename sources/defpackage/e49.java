package defpackage;
public final class e49 implements Runnable {
    public final byte a;
    public final i49 b;
    public final int c;

    public e49(i49 i49Var, int i, byte b) {
        this.a = b;
        this.b = i49Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        i49 i49Var = this.b;
        switch (b) {
            case 0:
                i49Var.b.f(i, i49Var.d.i(i));
                return;
            default:
                i49Var.b.f(i, i49Var.d.i(i));
                return;
        }
    }
}
