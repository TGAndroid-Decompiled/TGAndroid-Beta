package defpackage;
public final class ah9 {
    public mh9 a;
    public mh9 b;
    public sd6 c;
    public hb4[] d;
    public boolean e;
    public short f;

    public final bq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        f5f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        f5f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        f5f.a("Must set holder", z3);
        qd6 qd6Var = this.c.b;
        f5f.i(qd6Var, "Key must not be null");
        return new bq4(new wfd(this, this.c, this.d, this.e, this.f), new sxa(this, qd6Var, false, (byte) 10), (byte) 20);
    }
}
