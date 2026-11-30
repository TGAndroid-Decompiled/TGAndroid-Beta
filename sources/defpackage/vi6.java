package defpackage;
public final class vi6 implements Runnable {
    public final byte a;
    public final dj6 b;
    public final int c;

    public vi6(dj6 dj6Var, int i, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new vi6(dj6Var, i, (byte) 1));
                return;
            case 1:
                dj6Var.z(i);
                return;
            default:
                dj6Var.f.f[i].D(1.0f);
                return;
        }
    }
}
