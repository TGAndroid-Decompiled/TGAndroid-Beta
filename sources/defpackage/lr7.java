package defpackage;
public final class lr7 implements Runnable {
    public final byte a;
    public final ms7 b;
    public final int c;

    public lr7(ms7 ms7Var, int i, byte b) {
        this.a = b;
        this.b = ms7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        hs7 hs7Var;
        byte b = this.a;
        int i = this.c;
        ms7 ms7Var = this.b;
        switch (b) {
            case 0:
                ms7Var.Y1(i);
                return;
            case 1:
                if (!ms7Var.h && (hs7Var = ms7Var.b[i].g) != null) {
                    hs7Var.post(new lr7(ms7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                ms7Var.D1(i);
                return;
            case 3:
                ms7Var.F1(i);
                ms7Var.D1(i);
                ms7Var.Y1(i);
                return;
            default:
                ms7Var.F1(i);
                ms7Var.D1(i);
                ms7Var.g2();
                ms7Var.d2(i, false);
                return;
        }
    }
}
