package defpackage;
public final class h72 implements Runnable {
    public final byte a;
    public final d82 b;
    public final int c;

    public h72(d82 d82Var, int i, byte b) {
        this.a = b;
        this.b = d82Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        d82 d82Var = this.b;
        switch (b) {
            case 0:
                d82Var.h0(i, null);
                return;
            case 1:
                d82Var.d0(i);
                return;
            default:
                d82Var.h0(i, null);
                return;
        }
    }
}
