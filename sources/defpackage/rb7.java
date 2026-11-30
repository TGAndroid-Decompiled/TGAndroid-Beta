package defpackage;
public final class rb7 implements Runnable {
    public final byte a;
    public final yt2 b;
    public final int c;

    public rb7(yt2 yt2Var, int i, byte b) {
        this.a = b;
        this.b = yt2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yt2 yt2Var = this.b;
        switch (b) {
            case 0:
                yt2Var.accept(Integer.valueOf(i));
                return;
            default:
                yt2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
