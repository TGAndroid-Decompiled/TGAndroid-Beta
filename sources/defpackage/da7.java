package defpackage;
public final class da7 implements Runnable {
    public final byte a;
    public final sa7 b;

    public da7(sa7 sa7Var, byte b) {
        this.a = b;
        this.b = sa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                sa7Var.l();
                return;
            case 1:
                sa7Var.getClass();
                dva.f(false);
                dva dvaVar = sa7Var.i0;
                if (dvaVar != null) {
                    dvaVar.b(sa7Var.F);
                }
                ol.d3(new da7(sa7Var, (byte) 0));
                return;
            case 2:
                dva.f(false);
                dva dvaVar2 = sa7Var.i0;
                if (dvaVar2 != null) {
                    dvaVar2.b(sa7Var.F);
                }
                ol.d3(new da7(sa7Var, (byte) 3));
                return;
            default:
                sa7Var.k();
                return;
        }
    }
}
