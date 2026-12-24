package defpackage;
public final class g5g extends mxf {
    public final u6g n;

    public g5g(u6g u6gVar) {
        this.n = u6gVar;
    }

    @Override
    public final String a() {
        uzf uzfVar = (uzf) this.n.a.get();
        if (uzfVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return yz6.m("tag=[", String.valueOf(uzfVar.a), "]");
    }
}
