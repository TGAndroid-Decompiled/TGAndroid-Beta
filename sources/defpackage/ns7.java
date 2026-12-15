package defpackage;
public final class ns7 implements Runnable {
    public final byte a;
    public final pt7 b;
    public final int c;

    public ns7(pt7 pt7Var, int i, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        kt7 kt7Var;
        byte b = this.a;
        int i = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.X1(i);
                return;
            case 1:
                if (!pt7Var.h && (kt7Var = pt7Var.b[i].g) != null) {
                    kt7Var.post(new ns7(pt7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                pt7Var.C1(i);
                return;
            case 3:
                pt7Var.E1(i);
                pt7Var.C1(i);
                pt7Var.X1(i);
                return;
            default:
                pt7Var.E1(i);
                pt7Var.C1(i);
                pt7Var.f2();
                pt7Var.c2(i, false);
                return;
        }
    }
}
