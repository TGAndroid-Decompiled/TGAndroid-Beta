package defpackage;
public final class td9 {
    public fe9 a;
    public fe9 b;
    public lb6 c;
    public sa4[] d;
    public boolean e;
    public short f;

    public final xc9 a() {
        boolean z;
        boolean z2;
        boolean z3;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        z6i.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        z6i.a("Must set unregister function", z2);
        if (this.c != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        z6i.a("Must set holder", z3);
        jb6 jb6Var = this.c.b;
        z6i.i(jb6Var, "Key must not be null");
        return new xc9(new bgg(this, this.c, this.d, this.e, this.f), new xc9(this, jb6Var, false, (byte) 24), (byte) 1);
    }
}
