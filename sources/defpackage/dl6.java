package defpackage;
public final class dl6 implements Runnable {
    public final byte a;
    public final ll6 b;
    public final int c;

    public dl6(ll6 ll6Var, int i, byte b) {
        this.a = b;
        this.b = ll6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ll6 ll6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new dl6(ll6Var, i, (byte) 1));
                return;
            case 1:
                ll6Var.z(i);
                return;
            default:
                ll6Var.f.f[i].E(1.0f);
                return;
        }
    }
}
