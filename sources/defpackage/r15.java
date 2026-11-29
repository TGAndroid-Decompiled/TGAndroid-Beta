package defpackage;
public final class r15 implements Runnable {
    public final byte a;
    public final tz3 b;
    public final int c;

    public r15(tz3 tz3Var, int i, byte b) {
        this.a = b;
        this.b = tz3Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tz3 tz3Var = this.b;
        switch (b) {
            case 0:
                gy6 gy6Var = ((t15) ((wn3) tz3Var.f).d).d;
                if (gy6Var != null) {
                    gy6Var.j(i);
                    return;
                }
                return;
            default:
                gy6 gy6Var2 = ((t15) ((wn3) tz3Var.f).d).d;
                if (gy6Var2 != null) {
                    gy6Var2.k(i);
                    return;
                }
                return;
        }
    }
}
