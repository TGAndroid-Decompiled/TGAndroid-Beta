package defpackage;
public final class fg9 {
    public rg9 a;
    public rg9 b;
    public oc6 c;
    public eb4[] d;
    public boolean e;
    public short f;

    public final xp4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        r4f.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        r4f.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        r4f.a("Must set holder", z3);
        mc6 mc6Var = this.c.b;
        r4f.i(mc6Var, "Key must not be null");
        return new xp4(new kfd(this, this.c, this.d, this.e, this.f), new cxa(this, mc6Var, false, (byte) 10), (byte) 20);
    }
}
