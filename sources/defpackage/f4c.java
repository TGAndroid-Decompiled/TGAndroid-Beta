package defpackage;
public final class f4c extends g4c {
    @Override
    public final g4c B() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override
    public final w06 s() {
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
