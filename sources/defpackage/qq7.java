package defpackage;
public final class qq7 implements Runnable {
    public final byte a;
    public final rr7 b;
    public final int c;

    public qq7(rr7 rr7Var, int i, byte b) {
        this.a = b;
        this.b = rr7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        mr7 mr7Var;
        byte b = this.a;
        int i = this.c;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.T1(i);
                return;
            case 1:
                if (!rr7Var.h && (mr7Var = rr7Var.b[i].g) != null) {
                    mr7Var.post(new qq7(rr7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                rr7Var.y1(i);
                return;
            case 3:
                rr7Var.A1(i);
                rr7Var.y1(i);
                rr7Var.T1(i);
                return;
            default:
                rr7Var.A1(i);
                rr7Var.y1(i);
                rr7Var.b2();
                rr7Var.Y1(i, false);
                return;
        }
    }
}
