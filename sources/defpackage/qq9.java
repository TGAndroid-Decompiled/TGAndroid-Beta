package defpackage;
public final class qq9 {
    public cr9 a;
    public cr9 b;
    public al6 c;
    public ig4[] d;
    public boolean e;
    public short f;

    public final us4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        g4h.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g4h.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        g4h.a("Must set holder", z3);
        yk6 yk6Var = this.c.b;
        g4h.i(yk6Var, "Key must not be null");
        return new us4(new hef(this, this.c, this.d, this.e, this.f), new x5b(this, yk6Var, false, (byte) 11), (byte) 24);
    }
}
