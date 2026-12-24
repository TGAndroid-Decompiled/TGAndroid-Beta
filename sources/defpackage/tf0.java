package defpackage;
public final class tf0 extends sw5 {
    public final byte e;

    @Override
    public final jq6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                dt6 dt6Var = this.a;
                dt6Var.g = i;
                if (dt6Var.d() == '[') {
                    this.d++;
                    exb e = e("![");
                    dt6 dt6Var2 = this.a;
                    g01 g01Var = dt6Var2.i;
                    g01 g01Var2 = new g01(e, i, g01Var, dt6Var2.h, true);
                    if (g01Var != null) {
                        g01Var.d = true;
                    }
                    dt6Var2.i = g01Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                exb e2 = e("[");
                dt6 dt6Var3 = this.a;
                g01 g01Var3 = dt6Var3.i;
                g01 g01Var4 = new g01(e2, i2, g01Var3, dt6Var3.h, false);
                if (g01Var3 != null) {
                    g01Var3.d = true;
                }
                dt6Var3.i = g01Var4;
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
