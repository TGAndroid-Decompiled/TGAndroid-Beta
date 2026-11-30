package defpackage;
public final class vc9 {
    public hd9 a;
    public hd9 b;
    public ga6 c;
    public l94[] d;
    public boolean e;
    public short f;

    public final wn4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        r0f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        r0f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        r0f.a("Must set holder", z3);
        ea6 ea6Var = this.c.b;
        r0f.i(ea6Var, "Key must not be null");
        return new wn4(new nbd(this, this.c, this.d, this.e, this.f), new gbb(this, ea6Var, false, (byte) 10), (byte) 23);
    }
}
