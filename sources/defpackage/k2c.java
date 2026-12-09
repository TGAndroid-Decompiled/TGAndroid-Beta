package defpackage;
public final class k2c extends l2c {
    @Override
    public final l2c B() {
        super.s();
        this.m = new qz();
        return this;
    }

    @Override
    public final zz5 s() {
        B();
        return this;
    }

    @Override
    public final String toString() {
        qz qzVar = this.m;
        if (qzVar != null && qzVar.a > 0) {
            return "<" + z() + " " + this.m.toString() + ">";
        }
        return "<" + z() + ">";
    }
}
