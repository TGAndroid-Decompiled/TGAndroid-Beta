package defpackage;
public final class ho7 implements Runnable {
    public final byte a;
    public final oy2 b;
    public final int c;

    public ho7(oy2 oy2Var, int i, byte b) {
        this.a = b;
        this.b = oy2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.accept(Integer.valueOf(i));
                return;
            default:
                oy2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
