package defpackage;
public final class ok6 implements Runnable {
    public final byte a;
    public final wk6 b;
    public final int c;

    public ok6(wk6 wk6Var, int i, byte b) {
        this.a = b;
        this.b = wk6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wk6 wk6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ok6(wk6Var, i, (byte) 1));
                return;
            case 1:
                wk6Var.z(i);
                return;
            default:
                wk6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
