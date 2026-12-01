package defpackage;
public final class sj6 implements Runnable {
    public final byte a;
    public final ak6 b;
    public final int c;

    public sj6(ak6 ak6Var, int i, byte b) {
        this.a = b;
        this.b = ak6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new sj6(ak6Var, i, (byte) 1));
                return;
            case 1:
                ak6Var.z(i);
                return;
            default:
                ak6Var.f.f[i].D(1.0f);
                return;
        }
    }
}
