package defpackage;
public final class do7 implements Runnable {
    public final byte a;
    public final gy2 b;
    public final int c;

    public do7(gy2 gy2Var, int i, byte b) {
        this.a = b;
        this.b = gy2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gy2 gy2Var = this.b;
        switch (b) {
            case 0:
                gy2Var.accept(Integer.valueOf(i));
                return;
            default:
                gy2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
