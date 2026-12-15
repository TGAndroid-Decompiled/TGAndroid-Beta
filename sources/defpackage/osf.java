package defpackage;
public final class osf extends skf {
    public final cuf n;

    public osf(cuf cufVar) {
        this.n = cufVar;
    }

    @Override
    public final String a() {
        bnf bnfVar = (bnf) this.n.a.get();
        if (bnfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return jo4.x("tag=[", String.valueOf(bnfVar.a), "]");
    }
}
