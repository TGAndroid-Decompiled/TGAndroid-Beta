package defpackage;
public final class dj9 {
    public pj9 a;
    public pj9 b;
    public ze6 c;
    public tc4[] d;
    public boolean e;
    public short f;

    public final ey3 a() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        ryh.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        ryh.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        }
        ryh.a("Must set holder", z3);
        xe6 xe6Var = this.c.b;
        ryh.i(xe6Var, "Key must not be null");
        return new ey3(new l8g(this, this.c, this.d, this.e, this.f), new ul9(this, xe6Var, (byte) 17), (byte) 29);
    }
}
