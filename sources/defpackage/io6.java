package defpackage;
public final class io6 implements Runnable {
    public final byte a;
    public final po6 b;
    public final int c;

    public io6(po6 po6Var, int i, byte b) {
        this.a = b;
        this.b = po6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        po6 po6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new io6(po6Var, i, (byte) 1));
                return;
            case 1:
                po6Var.A(i);
                return;
            default:
                po6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
