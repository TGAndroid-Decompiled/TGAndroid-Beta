package defpackage;
public final class fi9 {
    public ri9 a;
    public ri9 b;
    public qe6 c;
    public xb4[] d;
    public boolean e;
    public short f;

    public final qq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        j7f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        j7f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        j7f.a("Must set holder", z3);
        oe6 oe6Var = this.c.b;
        j7f.i(oe6Var, "Key must not be null");
        return new qq4(new xhd(this, this.c, this.d, this.e, this.f), new eza(this, oe6Var, false, (byte) 10), (byte) 20);
    }
}
