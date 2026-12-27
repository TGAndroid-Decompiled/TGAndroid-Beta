package defpackage;
public final class moh extends sgh {
    public final aqh n;

    public moh(aqh aqhVar) {
        this.n = aqhVar;
    }

    @Override
    public final String a() {
        ajh ajhVar = (ajh) this.n.a.get();
        if (ajhVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return qz6.n("tag=[", String.valueOf(ajhVar.a), "]");
    }
}
