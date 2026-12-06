package defpackage;
public enum g4c extends m4c {
    public g4c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        char d = pl1Var.d();
        h2c h2cVar = m4c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            w1cVar.j();
            w1cVar.c = h2cVar;
            return;
        }
        w1cVar.j();
        w1cVar.c = h2cVar;
    }
}
