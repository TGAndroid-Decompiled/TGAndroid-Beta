package defpackage;
public final class eg0 extends d16 {
    public final byte e;

    @Override
    public final bv6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                vx6 vx6Var = this.a;
                vx6Var.g = i;
                if (vx6Var.d() == '[') {
                    this.d++;
                    z2c e = e("![");
                    vx6 vx6Var2 = this.a;
                    z01 z01Var = vx6Var2.i;
                    z01 z01Var2 = new z01(e, i, z01Var, vx6Var2.h, true);
                    if (z01Var != null) {
                        z01Var.d = true;
                    }
                    vx6Var2.i = z01Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                z2c e2 = e("[");
                vx6 vx6Var3 = this.a;
                z01 z01Var3 = vx6Var3.i;
                z01 z01Var4 = new z01(e2, i2, z01Var3, vx6Var3.h, false);
                if (z01Var3 != null) {
                    z01Var3.d = true;
                }
                vx6Var3.i = z01Var4;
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
