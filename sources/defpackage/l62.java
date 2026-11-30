package defpackage;
public final class l62 implements Runnable {
    public final byte a;
    public final h72 b;
    public final int c;

    public l62(h72 h72Var, int i, byte b) {
        this.a = b;
        this.b = h72Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        h72 h72Var = this.b;
        switch (b) {
            case 0:
                h72Var.h0(i, null);
                return;
            case 1:
                h72Var.d0(i);
                return;
            default:
                h72Var.h0(i, null);
                return;
        }
    }
}
