package defpackage;
public final class ke0 extends vq5 {
    public final byte e;

    @Override
    public final dk6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                lm6 lm6Var = this.a;
                lm6Var.g = i;
                if (lm6Var.d() == '[') {
                    this.d++;
                    fnb e = e("![");
                    lm6 lm6Var2 = this.a;
                    bz0 bz0Var = lm6Var2.i;
                    bz0 bz0Var2 = new bz0(e, i, bz0Var, lm6Var2.h, true);
                    if (bz0Var != null) {
                        bz0Var.d = true;
                    }
                    lm6Var2.i = bz0Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                fnb e2 = e("[");
                lm6 lm6Var3 = this.a;
                bz0 bz0Var3 = lm6Var3.i;
                bz0 bz0Var4 = new bz0(e2, i2, bz0Var3, lm6Var3.h, false);
                if (bz0Var3 != null) {
                    bz0Var3.d = true;
                }
                lm6Var3.i = bz0Var4;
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
