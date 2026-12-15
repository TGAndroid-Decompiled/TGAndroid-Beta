package defpackage;
public final class cq9 implements Runnable {
    public final byte a;
    public final mr9 b;
    public final int c;

    public cq9(mr9 mr9Var, int i, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                mr9Var.l4(i);
                return;
            case 1:
                mr9Var.k4(i);
                return;
            case 2:
                mr9Var.m4(i);
                return;
            default:
                mr9Var.scrollBy(0, i);
                return;
        }
    }
}
