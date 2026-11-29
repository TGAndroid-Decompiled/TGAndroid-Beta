package defpackage;
public final class nc7 implements Runnable {
    public final byte a;
    public final uu2 b;
    public final int c;

    public nc7(uu2 uu2Var, int i, byte b) {
        this.a = b;
        this.b = uu2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uu2 uu2Var = this.b;
        switch (b) {
            case 0:
                uu2Var.accept(Integer.valueOf(i));
                return;
            default:
                uu2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
