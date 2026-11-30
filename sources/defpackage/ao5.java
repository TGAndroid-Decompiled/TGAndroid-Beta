package defpackage;
public final class ao5 implements Runnable {
    public final byte a;
    public final co5 b;
    public final Boolean c;

    public ao5(co5 co5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = co5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        co5 co5Var = this.b;
        switch (b) {
            case 0:
                co5Var.h.u.remove(co5Var.a.e);
                gl.d3(new ao5(co5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                vn5 vn5Var = co5Var.a;
                if (booleanValue) {
                    ep7.f(vn5Var.o).k(143, vn5Var.e, vn5Var.p);
                    return;
                } else {
                    ep7.f(vn5Var.o).k(144, vn5Var.e, 2);
                    return;
                }
        }
    }
}
