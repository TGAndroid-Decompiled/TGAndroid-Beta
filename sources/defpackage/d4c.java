package defpackage;
public final class d4c extends e4c {
    @Override
    public final e4c B() {
        super.s();
        this.m = new pz();
        return this;
    }

    @Override
    public final v06 s() {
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
