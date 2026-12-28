package defpackage;
public final class r72 implements Runnable {
    public final byte a;
    public final o82 b;
    public final int c;

    public r72(o82 o82Var, int i, byte b) {
        this.a = b;
        this.b = o82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.w0(i, null);
                return;
            case 1:
                o82Var.s0(i);
                return;
            default:
                o82Var.w0(i, null);
                return;
        }
    }
}
