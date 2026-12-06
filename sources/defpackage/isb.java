package defpackage;
public final class isb extends pn6 {
    public String g;

    public isb(String str) {
        this.g = str;
    }

    @Override
    public final void a(vyd vydVar) {
        vydVar.o(this);
    }

    @Override
    public final String f() {
        return "literal=" + this.g;
    }
}
