package defpackage;
public final class hkf extends mcf {
    public final vlf n;

    public hkf(vlf vlfVar) {
        this.n = vlfVar;
    }

    @Override
    public final String a() {
        vef vefVar = (vef) this.n.a.get();
        if (vefVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return me4.y("tag=[", String.valueOf(vefVar.a), "]");
    }
}
