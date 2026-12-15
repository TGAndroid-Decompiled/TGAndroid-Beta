package defpackage;
public final class aq9 implements Runnable {
    public final byte a;
    public final kr9 b;
    public final int c;

    public aq9(kr9 kr9Var, int i, byte b) {
        this.a = b;
        this.b = kr9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kr9 kr9Var = this.b;
        switch (b) {
            case 0:
                kr9Var.l4(i);
                return;
            case 1:
                kr9Var.k4(i);
                return;
            case 2:
                kr9Var.m4(i);
                return;
            default:
                kr9Var.scrollBy(0, i);
                return;
        }
    }
}
