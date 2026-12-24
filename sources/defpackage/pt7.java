package defpackage;
public final class pt7 implements Runnable {
    public final byte a;
    public final su7 b;
    public final int c;

    public pt7(su7 su7Var, int i, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        nu7 nu7Var;
        byte b = this.a;
        int i = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.X1(i);
                return;
            case 1:
                if (!su7Var.h && (nu7Var = su7Var.b[i].h) != null) {
                    nu7Var.post(new pt7(su7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                su7Var.A1(i);
                return;
            case 3:
                su7Var.C1(i);
                su7Var.A1(i);
                su7Var.X1(i);
                return;
            default:
                su7Var.C1(i);
                su7Var.A1(i);
                su7Var.f2();
                su7Var.c2(i, false);
                return;
        }
    }
}
