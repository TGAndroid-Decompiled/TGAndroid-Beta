package defpackage;
public final class fh0 extends g26 {
    public final byte e;

    @Override
    public final iw6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                qy6 qy6Var = this.a;
                qy6Var.g = i;
                if (qy6Var.d() == '[') {
                    this.d++;
                    u3c e = e("![");
                    qy6 qy6Var2 = this.a;
                    x11 x11Var = qy6Var2.i;
                    x11 x11Var2 = new x11(e, i, x11Var, qy6Var2.h, true);
                    if (x11Var != null) {
                        x11Var.d = true;
                    }
                    qy6Var2.i = x11Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                u3c e2 = e("[");
                qy6 qy6Var3 = this.a;
                x11 x11Var3 = qy6Var3.i;
                x11 x11Var4 = new x11(e2, i2, x11Var3, qy6Var3.h, false);
                if (x11Var3 != null) {
                    x11Var3.d = true;
                }
                qy6Var3.i = x11Var4;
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
