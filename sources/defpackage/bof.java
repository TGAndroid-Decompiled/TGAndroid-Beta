package defpackage;
public final class bof extends ggf {
    public final ppf n;

    public bof(ppf ppfVar) {
        this.n = ppfVar;
    }

    @Override
    public final String a() {
        pif pifVar = (pif) this.n.a.get();
        if (pifVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return en4.x("tag=[", String.valueOf(pifVar.a), "]");
    }
}
