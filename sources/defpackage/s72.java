package defpackage;
public final class s72 implements Runnable {
    public final byte a;
    public final p82 b;
    public final int c;

    public s72(p82 p82Var, int i, byte b) {
        this.a = b;
        this.b = p82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p82 p82Var = this.b;
        switch (b) {
            case 0:
                p82Var.w0(i, null);
                return;
            case 1:
                p82Var.s0(i);
                return;
            default:
                p82Var.w0(i, null);
                return;
        }
    }
}
