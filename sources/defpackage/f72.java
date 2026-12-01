package defpackage;
public final class f72 implements Runnable {
    public final byte a;
    public final b82 b;
    public final int c;

    public f72(b82 b82Var, int i, byte b) {
        this.a = b;
        this.b = b82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82Var.v0(i, null);
                return;
            case 1:
                b82Var.r0(i);
                return;
            default:
                b82Var.v0(i, null);
                return;
        }
    }
}
