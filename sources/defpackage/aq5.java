package defpackage;
public final class aq5 implements Runnable {
    public final byte a;
    public final cq5 b;
    public final Boolean c;

    public aq5(cq5 cq5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = cq5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        cq5 cq5Var = this.b;
        switch (b) {
            case 0:
                cq5Var.h.u.remove(cq5Var.a.e);
                gl.d3(new aq5(cq5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                vp5 vp5Var = cq5Var.a;
                if (booleanValue) {
                    kr7.f(vp5Var.o).k(143, vp5Var.e, vp5Var.p);
                    return;
                } else {
                    kr7.f(vp5Var.o).k(144, vp5Var.e, 2);
                    return;
                }
        }
    }
}
