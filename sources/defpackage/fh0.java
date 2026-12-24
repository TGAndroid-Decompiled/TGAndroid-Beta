package defpackage;
public final class fh0 extends k26 {
    public final byte e;

    @Override
    public final lw6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                fz6 fz6Var = this.a;
                fz6Var.g = i;
                if (fz6Var.d() == '[') {
                    this.d++;
                    a5c e = e("![");
                    fz6 fz6Var2 = this.a;
                    z11 z11Var = fz6Var2.i;
                    z11 z11Var2 = new z11(e, i, z11Var, fz6Var2.h, true);
                    if (z11Var != null) {
                        z11Var.d = true;
                    }
                    fz6Var2.i = z11Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                a5c e2 = e("[");
                fz6 fz6Var3 = this.a;
                z11 z11Var3 = fz6Var3.i;
                z11 z11Var4 = new z11(e2, i2, z11Var3, fz6Var3.h, false);
                if (z11Var3 != null) {
                    z11Var3.d = true;
                }
                fz6Var3.i = z11Var4;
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
