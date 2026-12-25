package defpackage;
public final class tn7 implements Runnable {
    public final byte a;
    public final my2 b;
    public final int c;

    public tn7(my2 my2Var, int i, byte b) {
        this.a = b;
        this.b = my2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        my2 my2Var = this.b;
        switch (b) {
            case 0:
                my2Var.accept(Integer.valueOf(i));
                return;
            default:
                my2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
