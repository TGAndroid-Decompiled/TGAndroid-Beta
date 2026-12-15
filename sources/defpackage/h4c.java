package defpackage;
public final class h4c extends i4c {
    @Override
    public final i4c B() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override
    public final y06 s() {
        B();
        return this;
    }

    @Override
    public final String toString() {
        pz pzVar = this.m;
        if (pzVar != null && pzVar.a > 0) {
            return "<" + z() + " " + this.m.toString() + ">";
        }
        return "<" + z() + ">";
    }
}
