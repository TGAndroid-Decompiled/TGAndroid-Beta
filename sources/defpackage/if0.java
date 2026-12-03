package defpackage;
public final class if0 extends rt5 {
    public final byte e;

    @Override
    public final zm6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                gp6 gp6Var = this.a;
                gp6Var.g = i;
                if (gp6Var.d() == '[') {
                    this.d++;
                    oqb e = e("![");
                    gp6 gp6Var2 = this.a;
                    zz0 zz0Var = gp6Var2.i;
                    zz0 zz0Var2 = new zz0(e, i, zz0Var, gp6Var2.h, true);
                    if (zz0Var != null) {
                        zz0Var.d = true;
                    }
                    gp6Var2.i = zz0Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                oqb e2 = e("[");
                gp6 gp6Var3 = this.a;
                zz0 zz0Var3 = gp6Var3.i;
                zz0 zz0Var4 = new zz0(e2, i2, zz0Var3, gp6Var3.h, false);
                if (zz0Var3 != null) {
                    zz0Var3.d = true;
                }
                gp6Var3.i = zz0Var4;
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
