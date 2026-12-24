package defpackage;
public final class dk9 {
    public pk9 a;
    public pk9 b;
    public ff6 c;
    public vb4[] d;
    public boolean e;
    public short f;

    public final xq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        raf.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        raf.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        raf.a("Must set holder", z3);
        df6 df6Var = this.c.b;
        raf.i(df6Var, "Key must not be null");
        return new xq4(new lld(this, this.c, this.d, this.e, this.f), new awb(this, df6Var, (byte) 7), (byte) 22);
    }
}
