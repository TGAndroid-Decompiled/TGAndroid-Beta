package defpackage;
public final class bu7 implements Runnable {
    public final byte a;
    public final su7 b;
    public final tu7 c;

    public bu7(su7 su7Var, tu7 tu7Var, byte b) {
        this.a = b;
        this.b = su7Var;
        this.c = tu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu7 tu7Var = this.c;
        su7 su7Var = this.b;
        switch (b) {
            case 0:
                su7Var.y0(tu7Var.g);
                return;
            case 1:
                su7Var.y0(tu7Var.h);
                return;
            case 2:
                su7Var.y0(tu7Var.d);
                return;
            default:
                su7Var.getClass();
                if (!tu7Var.j) {
                    tu7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        nu7 nu7Var = su7Var.b[i].h;
                        if (nu7Var != null) {
                            nu7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
