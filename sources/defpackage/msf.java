package defpackage;
public final class msf extends qkf {
    public final auf n;

    public msf(auf aufVar) {
        this.n = aufVar;
    }

    @Override
    public final String a() {
        zmf zmfVar = (zmf) this.n.a.get();
        if (zmfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return jo4.x("tag=[", String.valueOf(zmfVar.a), "]");
    }
}
