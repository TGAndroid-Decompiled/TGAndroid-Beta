package defpackage;
public final class cof extends hgf {
    public final qpf n;

    public cof(qpf qpfVar) {
        this.n = qpfVar;
    }

    @Override
    public final String a() {
        qif qifVar = (qif) this.n.a.get();
        if (qifVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return jg4.y("tag=[", String.valueOf(qifVar.a), "]");
    }
}
