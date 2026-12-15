package defpackage;
public final class ci9 {
    public oi9 a;
    public oi9 b;
    public oe6 c;
    public vb4[] d;
    public boolean e;
    public short f;

    public final oq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        z6f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        z6f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        z6f.a("Must set holder", z3);
        me6 me6Var = this.c.b;
        z6f.i(me6Var, "Key must not be null");
        return new oq4(new ohd(this, this.c, this.d, this.e, this.f), new jgc(this, me6Var, false, (byte) 8), (byte) 20);
    }
}
