package defpackage;
public final class qo9 implements Runnable {
    public final byte a;
    public final cq9 b;
    public final int c;

    public qo9(cq9 cq9Var, int i, byte b) {
        this.a = b;
        this.b = cq9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cq9 cq9Var = this.b;
        switch (b) {
            case 0:
                cq9Var.l4(i);
                return;
            case 1:
                cq9Var.k4(i);
                return;
            case 2:
                cq9Var.m4(i);
                return;
            default:
                cq9Var.scrollBy(0, i);
                return;
        }
    }
}
