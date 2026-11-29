package defpackage;
public final class kf0 extends rr5 {
    public final byte e;

    @Override
    public final yk6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                fn6 fn6Var = this.a;
                fn6Var.g = i;
                if (fn6Var.d() == '[') {
                    this.d++;
                    rnb e = e("![");
                    fn6 fn6Var2 = this.a;
                    a01 a01Var = fn6Var2.i;
                    a01 a01Var2 = new a01(e, i, a01Var, fn6Var2.h, true);
                    if (a01Var != null) {
                        a01Var.d = true;
                    }
                    fn6Var2.i = a01Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                rnb e2 = e("[");
                fn6 fn6Var3 = this.a;
                a01 a01Var3 = fn6Var3.i;
                a01 a01Var4 = new a01(e2, i2, a01Var3, fn6Var3.h, false);
                if (a01Var3 != null) {
                    a01Var3.d = true;
                }
                fn6Var3.i = a01Var4;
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
