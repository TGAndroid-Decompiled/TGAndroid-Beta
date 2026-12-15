package defpackage;
public final class ii9 {
    public ui9 a;
    public ui9 b;
    public te6 c;
    public yb4[] d;
    public boolean e;
    public short f;

    public final rq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        n7f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        n7f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        n7f.a("Must set holder", z3);
        re6 re6Var = this.c.b;
        n7f.i(re6Var, "Key must not be null");
        return new rq4(new bid(this, this.c, this.d, this.e, this.f), new hza(this, re6Var, false, (byte) 10), (byte) 20);
    }
}
