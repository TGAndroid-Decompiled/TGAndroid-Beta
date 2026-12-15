package defpackage;
public final class gn6 implements Runnable {
    public final byte a;
    public final on6 b;
    public final int c;

    public gn6(on6 on6Var, int i, byte b) {
        this.a = b;
        this.b = on6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        on6 on6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new gn6(on6Var, i, (byte) 1));
                return;
            case 1:
                on6Var.z(i);
                return;
            default:
                on6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
