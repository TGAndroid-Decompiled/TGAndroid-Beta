package defpackage;
public final class ar7 implements Runnable {
    public final byte a;
    public final rr7 b;
    public final sr7 c;

    public ar7(rr7 rr7Var, sr7 sr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
        this.c = sr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sr7 sr7Var = this.c;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.w0(sr7Var.g);
                return;
            case 1:
                rr7Var.w0(sr7Var.h);
                return;
            case 2:
                rr7Var.w0(sr7Var.d);
                return;
            default:
                rr7Var.getClass();
                if (!sr7Var.j) {
                    sr7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        mr7 mr7Var = rr7Var.b[i].g;
                        if (mr7Var != null) {
                            mr7Var.h3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
