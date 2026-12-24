package defpackage;
public final class cz0 extends d6 {
    public final byte a;
    public final sz0 b;

    public cz0(sz0 sz0Var, byte b) {
        this.a = b;
        this.b = sz0Var;
    }

    @Override
    public final void b(int i) {
        byte b = this.a;
        sz0 sz0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    if (!sz0Var.H.A()) {
                        sz0Var.v();
                        return;
                    }
                    return;
                } else if (i == 2131296494) {
                    sz0Var.C0 = true;
                    sz0Var.m(true);
                    return;
                } else {
                    return;
                }
            default:
                if (i == -1) {
                    sz0Var.v();
                    return;
                }
                return;
        }
    }
}
