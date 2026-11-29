package defpackage;
public final class tkf extends ycf {
    public final hmf n;

    public tkf(hmf hmfVar) {
        this.n = hmfVar;
    }

    @Override
    public final String a() {
        hff hffVar = (hff) this.n.a.get();
        if (hffVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return te4.y("tag=[", String.valueOf(hffVar.a), "]");
    }
}
