package defpackage;
public final class jh9 {
    public vh9 a;
    public vh9 b;
    public td6 c;
    public ib4[] d;
    public boolean e;
    public short f;

    public final dq4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        o5f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        o5f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        o5f.a("Must set holder", z3);
        rd6 rd6Var = this.c.b;
        o5f.i(rd6Var, "Key must not be null");
        return new dq4(new dgd(this, this.c, this.d, this.e, this.f), new yxa(this, rd6Var, false, (byte) 10), (byte) 20);
    }
}
