package defpackage;
public final class pe9 {
    public bf9 a;
    public bf9 b;
    public xb6 c;
    public ab4[] d;
    public boolean e;
    public short f;

    public final sp4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        u2f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        u2f.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        u2f.a("Must set holder", z3);
        vb6 vb6Var = this.c.b;
        u2f.i(vb6Var, "Key must not be null");
        return new sp4(new pdd(this, this.c, this.d, this.e, this.f), new ipb(this, vb6Var, (byte) 7), (byte) 22);
    }
}
