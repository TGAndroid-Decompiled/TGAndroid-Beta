package defpackage;
public final class ke0 extends zr5 {
    public final byte e;

    @Override
    public final hl6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                on6 on6Var = this.a;
                on6Var.g = i;
                if (on6Var.d() == '[') {
                    this.d++;
                    nob e = e("![");
                    on6 on6Var2 = this.a;
                    bz0 bz0Var = on6Var2.i;
                    bz0 bz0Var2 = new bz0(e, i, bz0Var, on6Var2.h, true);
                    if (bz0Var != null) {
                        bz0Var.d = true;
                    }
                    on6Var2.i = bz0Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                nob e2 = e("[");
                on6 on6Var3 = this.a;
                bz0 bz0Var3 = on6Var3.i;
                bz0 bz0Var4 = new bz0(e2, i2, bz0Var3, on6Var3.h, false);
                if (bz0Var3 != null) {
                    bz0Var3.d = true;
                }
                on6Var3.i = bz0Var4;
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
