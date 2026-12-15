package defpackage;
public final class ksf extends okf {
    public final ytf n;

    public ksf(ytf ytfVar) {
        this.n = ytfVar;
    }

    @Override
    public final String a() {
        xmf xmfVar = (xmf) this.n.a.get();
        if (xmfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return io4.x("tag=[", String.valueOf(xmfVar.a), "]");
    }
}
