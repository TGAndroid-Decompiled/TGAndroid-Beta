package defpackage;
public final class jm6 implements Runnable {
    public final byte a;
    public final rm6 b;
    public final int c;

    public jm6(rm6 rm6Var, int i, byte b) {
        this.a = b;
        this.b = rm6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rm6 rm6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new jm6(rm6Var, i, (byte) 1));
                return;
            case 1:
                rm6Var.z(i);
                return;
            default:
                rm6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
