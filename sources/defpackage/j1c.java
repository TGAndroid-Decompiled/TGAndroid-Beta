package defpackage;
public final class j1c extends k1c {
    @Override
    public final k1c B() {
        super.s();
        this.m = new fz();
        return this;
    }

    @Override
    public final qy5 s() {
        B();
        return this;
    }

    @Override
    public final String toString() {
        fz fzVar = this.m;
        if (fzVar != null && fzVar.a > 0) {
            return "<" + z() + " " + this.m.toString() + ">";
        }
        return "<" + z() + ">";
    }
}
