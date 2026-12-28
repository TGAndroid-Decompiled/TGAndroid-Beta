package defpackage;
public final class rfe extends wp6 {
    public String g;

    public rfe(String str) {
        this.g = str;
    }

    @Override
    public final void a(eog eogVar) {
        eogVar.o(this);
    }

    @Override
    public final String f() {
        return "literal=" + this.g;
    }
}
