package defpackage;
public final class uei extends a7i {
    public final igi n;

    public uei(igi igiVar) {
        this.n = igiVar;
    }

    @Override
    public final String a() {
        i9i i9iVar = (i9i) this.n.a.get();
        if (i9iVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return ss6.o("tag=[", String.valueOf(i9iVar.a), "]");
    }
}
