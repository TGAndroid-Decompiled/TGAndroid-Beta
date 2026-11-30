package defpackage;
public final class du7 implements Runnable {
    public final byte a;
    public final hu7 b;

    public du7(hu7 hu7Var, byte b) {
        this.a = b;
        this.b = hu7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hu7 hu7Var = this.b;
        switch (b) {
            case 0:
                if (hu7Var.k2) {
                    hu7Var.k2 = false;
                    hu7Var.c2.setLoading(false);
                    hu7Var.b1();
                    return;
                }
                return;
            case 1:
                if (!hu7Var.i2) {
                    hu7Var.i2 = true;
                    hu7Var.h2 = false;
                    hu7Var.g2 = false;
                    hu7Var.dismiss();
                    Runnable runnable = hu7Var.q2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }
                if (!hu7Var.j2) {
                    hu7Var.j2 = true;
                    i75 i75Var = hu7Var.s2;
                    if (i75Var != null) {
                        i75Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                hu7Var.a1();
                return;
            default:
                hu7Var.dismiss();
                return;
        }
    }
}
