package defpackage;
public final class qh6 implements Runnable {
    public final byte a;
    public final yh6 b;
    public final int c;

    public qh6(yh6 yh6Var, int i, byte b) {
        this.a = b;
        this.b = yh6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yh6 yh6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new qh6(yh6Var, i, (byte) 1));
                return;
            case 1:
                yh6Var.z(i);
                return;
            default:
                yh6Var.f.f[i].D(1.0f);
                return;
        }
    }
}
