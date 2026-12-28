package defpackage;
public final class nn6 implements Runnable {
    public final byte a;
    public final un6 b;
    public final int c;

    public nn6(un6 un6Var, int i, byte b) {
        this.a = b;
        this.b = un6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        un6 un6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new nn6(un6Var, i, (byte) 1));
                return;
            case 1:
                un6Var.A(i);
                return;
            default:
                un6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
