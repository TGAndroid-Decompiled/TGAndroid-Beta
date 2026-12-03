package defpackage;
public final class fa7 implements Runnable {
    public final byte a;
    public final ua7 b;

    public fa7(ua7 ua7Var, byte b) {
        this.a = b;
        this.b = ua7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ua7 ua7Var = this.b;
        switch (b) {
            case 0:
                ua7Var.l();
                return;
            case 1:
                ua7Var.getClass();
                eva.f(false);
                eva evaVar = ua7Var.i0;
                if (evaVar != null) {
                    evaVar.b(ua7Var.F);
                }
                pl.e3(new fa7(ua7Var, (byte) 0));
                return;
            case 2:
                eva.f(false);
                eva evaVar2 = ua7Var.i0;
                if (evaVar2 != null) {
                    evaVar2.b(ua7Var.F);
                }
                pl.e3(new fa7(ua7Var, (byte) 3));
                return;
            default:
                ua7Var.k();
                return;
        }
    }
}
