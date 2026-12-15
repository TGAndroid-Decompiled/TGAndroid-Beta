package defpackage;
public final class vp9 implements Runnable {
    public final byte a;
    public final gr9 b;
    public final int c;

    public vp9(gr9 gr9Var, int i, byte b) {
        this.a = b;
        this.b = gr9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gr9 gr9Var = this.b;
        switch (b) {
            case 0:
                gr9Var.l4(i);
                return;
            case 1:
                gr9Var.k4(i);
                return;
            case 2:
                gr9Var.m4(i);
                return;
            default:
                gr9Var.scrollBy(0, i);
                return;
        }
    }
}
