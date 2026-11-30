package defpackage;
public final class ob9 {
    public ac9 a;
    public ac9 b;
    public d96 c;
    public j94[] d;
    public boolean e;
    public short f;

    public final rn4 a() {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (this.a != null) {
            z = true;
        } else {
            z = false;
        }
        vye.a("Must set register function", z);
        if (this.b != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        vye.a("Must set unregister function", z2);
        if (this.c == null) {
            z3 = false;
        }
        vye.a("Must set holder", z3);
        b96 b96Var = this.c.b;
        vye.i(b96Var, "Key must not be null");
        return new rn4(new v9d(this, this.c, this.d, this.e, this.f), new z9b(this, b96Var, false, (byte) 10), (byte) 23);
    }
}
