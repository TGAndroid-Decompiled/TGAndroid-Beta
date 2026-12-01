package defpackage;
public final class bnf extends gff {
    public final pof n;

    public bnf(pof pofVar) {
        this.n = pofVar;
    }

    @Override
    public final String a() {
        phf phfVar = (phf) this.n.a.get();
        if (phfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return sw6.o("tag=[", String.valueOf(phfVar.a), "]");
    }
}
