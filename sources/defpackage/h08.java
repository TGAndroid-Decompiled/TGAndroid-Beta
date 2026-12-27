package defpackage;
public final class h08 implements Runnable {
    public final byte a;
    public final y08 b;
    public final z08 c;

    public h08(y08 y08Var, z08 z08Var, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = z08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z08 z08Var = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.F0(z08Var.g);
                return;
            case 1:
                y08Var.F0(z08Var.h);
                return;
            case 2:
                y08Var.F0(z08Var.d);
                return;
            default:
                y08Var.getClass();
                if (!z08Var.j) {
                    z08Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        t08 t08Var = y08Var.b[i].h;
                        if (t08Var != null) {
                            t08Var.j3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
