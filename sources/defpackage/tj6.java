package defpackage;
public final class tj6 implements Runnable {
    public final byte a;
    public final bk6 b;
    public final int c;

    public tj6(bk6 bk6Var, int i, byte b) {
        this.a = b;
        this.b = bk6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new tj6(bk6Var, i, (byte) 1));
                return;
            case 1:
                bk6Var.z(i);
                return;
            default:
                bk6Var.f.f[i].D(1.0f);
                return;
        }
    }
}
