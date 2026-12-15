package defpackage;
public final class jn6 implements Runnable {
    public final byte a;
    public final rn6 b;
    public final int c;

    public jn6(rn6 rn6Var, int i, byte b) {
        this.a = b;
        this.b = rn6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rn6 rn6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new jn6(rn6Var, i, (byte) 1));
                return;
            case 1:
                rn6Var.z(i);
                return;
            default:
                rn6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
