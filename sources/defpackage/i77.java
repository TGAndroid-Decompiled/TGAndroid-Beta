package defpackage;
public final class i77 implements Runnable {
    public final byte a;
    public final x77 b;

    public i77(x77 x77Var, byte b) {
        this.a = b;
        this.b = x77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x77 x77Var = this.b;
        switch (b) {
            case 0:
                x77Var.l();
                return;
            case 1:
                x77Var.getClass();
                yra.f(false);
                yra yraVar = x77Var.i0;
                if (yraVar != null) {
                    yraVar.b(x77Var.F);
                }
                gl.d3(new i77(x77Var, (byte) 0));
                return;
            case 2:
                yra.f(false);
                yra yraVar2 = x77Var.i0;
                if (yraVar2 != null) {
                    yraVar2.b(x77Var.F);
                }
                gl.d3(new i77(x77Var, (byte) 3));
                return;
            default:
                x77Var.k();
                return;
        }
    }
}
