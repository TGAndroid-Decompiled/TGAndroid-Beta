package defpackage;
public final class uq7 implements Runnable {
    public final byte a;
    public final lr7 b;
    public final mr7 c;

    public uq7(lr7 lr7Var, mr7 mr7Var, byte b) {
        this.a = b;
        this.b = lr7Var;
        this.c = mr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mr7 mr7Var = this.c;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.w0(mr7Var.g);
                return;
            case 1:
                lr7Var.w0(mr7Var.h);
                return;
            case 2:
                lr7Var.w0(mr7Var.d);
                return;
            default:
                lr7Var.getClass();
                if (!mr7Var.j) {
                    mr7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        gr7 gr7Var = lr7Var.b[i].g;
                        if (gr7Var != null) {
                            gr7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
