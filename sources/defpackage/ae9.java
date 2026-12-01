package defpackage;
public final class ae9 {
    public me9 a;
    public me9 b;
    public eb6 c;
    public ga4[] d;
    public boolean e;
    public short f;

    public final zo4 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        x1f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        x1f.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        x1f.a("Must set holder", z3);
        cb6 cb6Var = this.c.b;
        x1f.i(cb6Var, "Key must not be null");
        return new zo4(new rcd(this, this.c, this.d, this.e, this.f), new xhb(this, cb6Var, (byte) 9), (byte) 22);
    }
}
