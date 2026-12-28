package defpackage;
public final class qt5 implements Runnable {
    public final byte a;
    public final st5 b;
    public final Boolean c;

    public qt5(st5 st5Var, Boolean bool, byte b) {
        this.a = b;
        this.b = st5Var;
        this.c = bool;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Boolean bool = this.c;
        st5 st5Var = this.b;
        switch (b) {
            case 0:
                st5Var.h.u.remove(st5Var.a.e);
                nm.h3(new qt5(st5Var, bool, (byte) 1));
                return;
            default:
                boolean booleanValue = bool.booleanValue();
                lt5 lt5Var = st5Var.a;
                if (booleanValue) {
                    yv7.f(lt5Var.o).k(145, lt5Var.e, lt5Var.p);
                    return;
                } else {
                    yv7.f(lt5Var.o).k(146, lt5Var.e, 2);
                    return;
                }
        }
    }
}
