package defpackage;
public final class l08 implements Runnable {
    public final byte a;
    public final c18 b;
    public final d18 c;

    public l08(c18 c18Var, d18 d18Var, byte b) {
        this.a = b;
        this.b = c18Var;
        this.c = d18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d18 d18Var = this.c;
        c18 c18Var = this.b;
        switch (b) {
            case 0:
                c18Var.F0(d18Var.g);
                return;
            case 1:
                c18Var.F0(d18Var.h);
                return;
            case 2:
                c18Var.F0(d18Var.d);
                return;
            default:
                c18Var.getClass();
                if (!d18Var.j) {
                    d18Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        x08 x08Var = c18Var.b[i].h;
                        if (x08Var != null) {
                            x08Var.j3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
