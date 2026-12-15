package defpackage;
public final class tf0 extends fw5 {
    public final byte e;

    @Override
    public final rp6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                yr6 yr6Var = this.a;
                yr6Var.g = i;
                if (yr6Var.d() == '[') {
                    this.d++;
                    uub e = e("![");
                    yr6 yr6Var2 = this.a;
                    j01 j01Var = yr6Var2.i;
                    j01 j01Var2 = new j01(e, i, j01Var, yr6Var2.h, true);
                    if (j01Var != null) {
                        j01Var.d = true;
                    }
                    yr6Var2.i = j01Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                uub e2 = e("[");
                yr6 yr6Var3 = this.a;
                j01 j01Var3 = yr6Var3.i;
                j01 j01Var4 = new j01(e2, i2, j01Var3, yr6Var3.h, false);
                if (j01Var3 != null) {
                    j01Var3.d = true;
                }
                yr6Var3.i = j01Var4;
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
