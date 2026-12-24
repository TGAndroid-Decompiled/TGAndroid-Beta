package defpackage;
public final class t72 implements Runnable {
    public final byte a;
    public final q82 b;
    public final int c;

    public t72(q82 q82Var, int i, byte b) {
        this.a = b;
        this.b = q82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        q82 q82Var = this.b;
        switch (b) {
            case 0:
                q82Var.w0(i, null);
                return;
            case 1:
                q82Var.s0(i);
                return;
            default:
                q82Var.w0(i, null);
                return;
        }
    }
}
