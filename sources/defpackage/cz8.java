package defpackage;
public final class cz8 implements Runnable {
    public final byte a;
    public final kz8 b;

    public cz8(kz8 kz8Var, boolean z) {
        this.a = (byte) 0;
        this.b = kz8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new cz8(kz8Var, (byte) 3));
                eg2 eg2Var = kz8Var.P;
                if (eg2Var != null) {
                    eg2Var.setVisibility(0);
                    eg2 eg2Var2 = kz8Var.P;
                    eg2Var2.j6 = null;
                    eg2Var2.invalidate();
                }
                qw1 qw1Var = kz8Var.i0;
                if (qw1Var != null) {
                    cn.g3(qw1Var);
                    kz8Var.i0 = null;
                    return;
                }
                return;
            case 1:
                kz8Var.b(false);
                return;
            case 2:
                kz8Var.b(false);
                return;
            default:
                kz8Var.c();
                return;
        }
    }

    public cz8(kz8 kz8Var, byte b) {
        this.a = b;
        this.b = kz8Var;
    }
}
