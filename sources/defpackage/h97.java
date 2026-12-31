package defpackage;
public final class h97 implements Runnable {
    public final byte a;
    public final w97 b;

    public h97(w97 w97Var, byte b) {
        this.a = b;
        this.b = w97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                w97Var.l();
                return;
            case 1:
                w97Var.getClass();
                rsa.f(false);
                rsa rsaVar = w97Var.l0;
                if (rsaVar != null) {
                    rsaVar.b(w97Var.I);
                }
                pm.h3(new h97(w97Var, (byte) 0));
                return;
            case 2:
                rsa.f(false);
                rsa rsaVar2 = w97Var.l0;
                if (rsaVar2 != null) {
                    rsaVar2.b(w97Var.I);
                }
                pm.h3(new h97(w97Var, (byte) 3));
                return;
            default:
                w97Var.k();
                return;
        }
    }
}
