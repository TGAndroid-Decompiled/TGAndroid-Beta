package defpackage;
public final class qpf extends vhf {
    public final erf n;

    public qpf(erf erfVar) {
        this.n = erfVar;
    }

    @Override
    public final String a() {
        ekf ekfVar = (ekf) this.n.a.get();
        if (ekfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return wx6.o("tag=[", String.valueOf(ekfVar.a), "]");
    }
}
