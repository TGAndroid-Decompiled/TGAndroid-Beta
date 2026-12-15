package defpackage;
public enum u6c extends a7c {
    public u6c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        v4c v4cVar = a7c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            k4cVar.j();
            k4cVar.c = v4cVar;
            return;
        }
        k4cVar.j();
        k4cVar.c = v4cVar;
    }
}
