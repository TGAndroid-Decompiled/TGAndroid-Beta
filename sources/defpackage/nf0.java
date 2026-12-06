package defpackage;
public final class nf0 extends fu5 {
    public final byte e;

    @Override
    public final pn6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                wp6 wp6Var = this.a;
                wp6Var.g = i;
                if (wp6Var.d() == '[') {
                    this.d++;
                    isb e = e("![");
                    wp6 wp6Var2 = this.a;
                    e01 e01Var = wp6Var2.i;
                    e01 e01Var2 = new e01(e, i, e01Var, wp6Var2.h, true);
                    if (e01Var != null) {
                        e01Var.d = true;
                    }
                    wp6Var2.i = e01Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                isb e2 = e("[");
                wp6 wp6Var3 = this.a;
                e01 e01Var3 = wp6Var3.i;
                e01 e01Var4 = new e01(e2, i2, e01Var3, wp6Var3.h, false);
                if (e01Var3 != null) {
                    e01Var3.d = true;
                }
                wp6Var3.i = e01Var4;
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
