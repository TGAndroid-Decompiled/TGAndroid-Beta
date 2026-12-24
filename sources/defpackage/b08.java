package defpackage;
public final class b08 implements Runnable {
    public final byte a;
    public final c18 b;
    public final int c;

    public b08(c18 c18Var, int i, byte b) {
        this.a = b;
        this.b = c18Var;
        this.c = i;
    }

    @Override
    public final void run() {
        x08 x08Var;
        byte b = this.a;
        int i = this.c;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.e2(i);
                return;
            case 1:
                if (!c18Var.h && (x08Var = c18Var.b[i].h) != null) {
                    x08Var.post(new b08(c18Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                c18Var.H1(i);
                return;
            case 3:
                c18Var.J1(i);
                c18Var.H1(i);
                c18Var.e2(i);
                return;
            default:
                c18Var.J1(i);
                c18Var.H1(i);
                c18Var.m2();
                c18Var.j2(i, false);
                return;
        }
    }
}
