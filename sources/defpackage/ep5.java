package defpackage;
public final class ep5 implements Runnable {
    public final byte a;
    public final gp5 b;
    public final Boolean c;

    public ep5(gp5 gp5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = gp5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        gp5 gp5Var = this.b;
        switch (b) {
            case 0:
                gp5Var.h.u.remove(gp5Var.a.e);
                hl.d3(new ep5(gp5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                zo5 zo5Var = gp5Var.a;
                if (booleanValue) {
                    lq7.f(zo5Var.o).k(143, zo5Var.e, zo5Var.p);
                    return;
                } else {
                    lq7.f(zo5Var.o).k(144, zo5Var.e, 2);
                    return;
                }
        }
    }
}
