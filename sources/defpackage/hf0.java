package defpackage;
public final class hf0 extends pt5 {
    public final byte e;

    @Override
    public final xm6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                ep6 ep6Var = this.a;
                ep6Var.g = i;
                if (ep6Var.d() == '[') {
                    this.d++;
                    nqb e = e("![");
                    ep6 ep6Var2 = this.a;
                    yz0 yz0Var = ep6Var2.i;
                    yz0 yz0Var2 = new yz0(e, i, yz0Var, ep6Var2.h, true);
                    if (yz0Var != null) {
                        yz0Var.d = true;
                    }
                    ep6Var2.i = yz0Var2;
                    return e;
                }
                return null;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                nqb e2 = e("[");
                ep6 ep6Var3 = this.a;
                yz0 yz0Var3 = ep6Var3.i;
                yz0 yz0Var4 = new yz0(e2, i2, yz0Var3, ep6Var3.h, false);
                if (yz0Var3 != null) {
                    yz0Var3.d = true;
                }
                ep6Var3.i = yz0Var4;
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
