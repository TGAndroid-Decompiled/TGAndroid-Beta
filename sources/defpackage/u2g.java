package defpackage;
public final class u2g extends zuf {
    public final i4g n;

    public u2g(i4g i4gVar) {
        this.n = i4gVar;
    }

    @Override
    public final String a() {
        hxf hxfVar = (hxf) this.n.a.get();
        if (hxfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return ny6.m("tag=[", String.valueOf(hxfVar.a), "]");
    }
}
