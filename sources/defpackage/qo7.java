package defpackage;
public final class qo7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final fp7 c;

    public qo7(ep7 ep7Var, fp7 fp7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = fp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fp7 fp7Var = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.l0(fp7Var.g);
                return;
            case 1:
                ep7Var.l0(fp7Var.h);
                return;
            case 2:
                ep7Var.l0(fp7Var.d);
                return;
            default:
                ep7Var.getClass();
                if (!fp7Var.j) {
                    fp7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        ap7 ap7Var = ep7Var.b[i].f;
                        if (ap7Var != null) {
                            ap7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
