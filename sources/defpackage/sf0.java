package defpackage;
public final class sf0 extends jv5 {
    public final byte e;

    @Override
    public final vo6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                dr6 dr6Var = this.a;
                dr6Var.g = i;
                if (dr6Var.d() == '[') {
                    this.d++;
                    etb e = e("![");
                    dr6 dr6Var2 = this.a;
                    j01 j01Var = dr6Var2.i;
                    j01 j01Var2 = new j01(e, i, j01Var, dr6Var2.h, true);
                    if (j01Var != null) {
                        j01Var.d = true;
                    }
                    dr6Var2.i = j01Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                etb e2 = e("[");
                dr6 dr6Var3 = this.a;
                j01 j01Var3 = dr6Var3.i;
                j01 j01Var4 = new j01(e2, i2, j01Var3, dr6Var3.h, false);
                if (j01Var3 != null) {
                    j01Var3.d = true;
                }
                dr6Var3.i = j01Var4;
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
