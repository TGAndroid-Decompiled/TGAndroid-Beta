package defpackage;
public final class bu6 implements Runnable {
    public final byte a;
    public final iu6 b;
    public final int c;

    public bu6(iu6 iu6Var, int i, byte b) {
        this.a = b;
        this.b = iu6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        iu6 iu6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new bu6(iu6Var, i, (byte) 1));
                return;
            case 1:
                iu6Var.z(i);
                return;
            default:
                iu6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
