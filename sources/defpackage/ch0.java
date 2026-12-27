package defpackage;
public final class ch0 extends c26 {
    public final byte e;

    @Override
    public final ew6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                yy6 yy6Var = this.a;
                yy6Var.g = i;
                if (yy6Var.d() == '[') {
                    this.d++;
                    fod e = e("![");
                    yy6 yy6Var2 = this.a;
                    t11 t11Var = yy6Var2.i;
                    t11 t11Var2 = new t11(e, i, t11Var, yy6Var2.h, true);
                    if (t11Var != null) {
                        t11Var.d = true;
                    }
                    yy6Var2.i = t11Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                fod e2 = e("[");
                yy6 yy6Var3 = this.a;
                t11 t11Var3 = yy6Var3.i;
                t11 t11Var4 = new t11(e2, i2, t11Var3, yy6Var3.h, false);
                if (t11Var3 != null) {
                    t11Var3.d = true;
                }
                yy6Var3.i = t11Var4;
                return e2;
        }
    }

    @Override
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
