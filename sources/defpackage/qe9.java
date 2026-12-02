package defpackage;
public final class qe9 {
    public cf9 a;
    public cf9 b;
    public yb6 c;
    public bb4[] d;
    public boolean e;
    public short f;

    public final tp4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        v2f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        v2f.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        v2f.a("Must set holder", z3);
        wb6 wb6Var = this.c.b;
        v2f.i(wb6Var, "Key must not be null");
        return new tp4(new qdd(this, this.c, this.d, this.e, this.f), new jpb(this, wb6Var, (byte) 7), (byte) 22);
    }
}
