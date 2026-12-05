package defpackage;
public final class if0 extends yt5 {
    public final byte e;

    @Override
    public final jn6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                qp6 qp6Var = this.a;
                qp6Var.g = i;
                if (qp6Var.d() == '[') {
                    this.d++;
                    bsb e = e("![");
                    qp6 qp6Var2 = this.a;
                    zz0 zz0Var = qp6Var2.i;
                    zz0 zz0Var2 = new zz0(e, i, zz0Var, qp6Var2.h, true);
                    if (zz0Var != null) {
                        zz0Var.d = true;
                    }
                    qp6Var2.i = zz0Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                bsb e2 = e("[");
                qp6 qp6Var3 = this.a;
                zz0 zz0Var3 = qp6Var3.i;
                zz0 zz0Var4 = new zz0(e2, i2, zz0Var3, qp6Var3.h, false);
                if (zz0Var3 != null) {
                    zz0Var3.d = true;
                }
                qp6Var3.i = zz0Var4;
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
