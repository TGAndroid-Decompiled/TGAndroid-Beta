package defpackage;
public final class a87 extends z77 {
    public final byte D3;
    public final d87 E3;

    public a87(d87 d87Var, int i, thc thcVar, int i2) {
        super(i, thcVar, true, false);
        this.E3 = d87Var;
        this.D3 = i2;
    }

    @Override
    public final boolean D5() {
        if (this.E3.k) {
            return false;
        }
        return super.D5();
    }

    @Override
    public final void o0(s8d s8dVar) {
        super.o0(s8dVar);
        if (this.D3 == 2) {
            this.E3.b(this);
        }
    }
}
