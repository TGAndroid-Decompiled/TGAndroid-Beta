package defpackage;
public enum n6c extends t6c {
    public n6c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        o4c o4cVar = t6c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            d4cVar.j();
            d4cVar.c = o4cVar;
            return;
        }
        d4cVar.j();
        d4cVar.c = o4cVar;
    }
}
