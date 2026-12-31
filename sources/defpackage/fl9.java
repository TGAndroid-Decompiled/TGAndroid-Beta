package defpackage;
public final class fl9 implements Runnable {
    public final byte a;
    public final om9 b;
    public final int c;

    public fl9(om9 om9Var, int i, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                om9Var.n4(i);
                return;
            case 1:
                om9Var.m4(i);
                return;
            case 2:
                om9Var.o4(i);
                return;
            default:
                om9Var.scrollBy(0, i);
                return;
        }
    }
}
