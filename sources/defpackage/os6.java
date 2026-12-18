package defpackage;
public final class os6 implements Runnable {
    public final byte a;
    public final ys6 b;
    public final int c;

    public os6(ys6 ys6Var, int i, byte b) {
        this.a = b;
        this.b = ys6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ys6 ys6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new os6(ys6Var, i, (byte) 1));
                return;
            case 1:
                ys6Var.y(i);
                return;
            default:
                ys6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
