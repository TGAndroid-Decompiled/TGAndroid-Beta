package defpackage;
public enum n9c extends t9c {
    public n9c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        o7c o7cVar = t9c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            d7cVar.j();
            d7cVar.c = o7cVar;
            return;
        }
        d7cVar.j();
        d7cVar.c = o7cVar;
    }
}
