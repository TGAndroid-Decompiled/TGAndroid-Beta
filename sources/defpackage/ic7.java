package defpackage;
public final class ic7 implements Runnable {
    public final byte a;
    public final yc7 b;

    public ic7(yc7 yc7Var, byte b) {
        this.a = b;
        this.b = yc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yc7 yc7Var = this.b;
        switch (b) {
            case 0:
                yc7Var.l();
                return;
            case 1:
                yc7Var.getClass();
                yya.f(false);
                yya yyaVar = yc7Var.i0;
                if (yyaVar != null) {
                    yyaVar.b(yc7Var.F);
                }
                bm.f3(new ic7(yc7Var, (byte) 0));
                return;
            case 2:
                yya.f(false);
                yya yyaVar2 = yc7Var.i0;
                if (yyaVar2 != null) {
                    yyaVar2.b(yc7Var.F);
                }
                bm.f3(new ic7(yc7Var, (byte) 3));
                return;
            default:
                yc7Var.k();
                return;
        }
    }
}
