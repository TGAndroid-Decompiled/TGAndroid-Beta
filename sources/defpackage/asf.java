package defpackage;
public final class asf extends ekf {
    public final otf n;

    public asf(otf otfVar) {
        this.n = otfVar;
    }

    @Override
    public final String a() {
        nmf nmfVar = (nmf) this.n.a.get();
        if (nmfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return go4.x("tag=[", String.valueOf(nmfVar.a), "]");
    }
}
