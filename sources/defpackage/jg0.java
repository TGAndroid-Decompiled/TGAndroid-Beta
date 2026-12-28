package defpackage;
public final class jg0 extends mw5 {
    public final byte e;

    @Override
    public final wp6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                as6 as6Var = this.a;
                as6Var.g = i;
                if (as6Var.d() == '[') {
                    this.d++;
                    rfe e = e("![");
                    as6 as6Var2 = this.a;
                    r01 r01Var = as6Var2.i;
                    r01 r01Var2 = new r01(e, i, r01Var, as6Var2.h, true);
                    if (r01Var != null) {
                        r01Var.d = true;
                    }
                    as6Var2.i = r01Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                rfe e2 = e("[");
                as6 as6Var3 = this.a;
                r01 r01Var3 = as6Var3.i;
                r01 r01Var4 = new r01(e2, i2, r01Var3, as6Var3.h, false);
                if (r01Var3 != null) {
                    r01Var3.d = true;
                }
                as6Var3.i = r01Var4;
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
