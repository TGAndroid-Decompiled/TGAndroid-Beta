package defpackage;
public final class vt6 implements Runnable {
    public final byte a;
    public final cu6 b;
    public final int c;

    public vt6(cu6 cu6Var, int i, byte b) {
        this.a = b;
        this.b = cu6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cu6 cu6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new vt6(cu6Var, i, (byte) 1));
                return;
            case 1:
                cu6Var.z(i);
                return;
            default:
                cu6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
