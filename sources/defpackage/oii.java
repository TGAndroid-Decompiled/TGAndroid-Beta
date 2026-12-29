package defpackage;
public final class oii extends tai {
    public final cki n;

    public oii(cki ckiVar) {
        this.n = ckiVar;
    }

    @Override
    public final String a() {
        bdi bdiVar = (bdi) this.n.a.get();
        if (bdiVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return zt6.o("tag=[", String.valueOf(bdiVar.a), "]");
    }
}
