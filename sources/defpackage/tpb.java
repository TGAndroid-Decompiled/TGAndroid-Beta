package defpackage;
public final class tpb extends fm6 {
    public String g;

    public tpb(String str) {
        this.g = str;
    }

    @Override
    public final void a(bwd bwdVar) {
        bwdVar.o(this);
    }

    @Override
    public final String f() {
        return "literal=" + this.g;
    }
}
