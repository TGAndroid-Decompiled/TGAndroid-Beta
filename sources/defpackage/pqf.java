package defpackage;
public final class pqf extends uif {
    public final dsf n;

    public pqf(dsf dsfVar) {
        this.n = dsfVar;
    }

    @Override
    public final String a() {
        dlf dlfVar = (dlf) this.n.a.get();
        if (dlfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return bh4.y("tag=[", String.valueOf(dlfVar.a), "]");
    }
}
