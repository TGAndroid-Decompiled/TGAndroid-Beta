package defpackage;
public enum k2c extends q2c {
    public k2c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        l0c l0cVar = q2c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            a0cVar.j();
            a0cVar.c = l0cVar;
            return;
        }
        a0cVar.j();
        a0cVar.c = l0cVar;
    }
}
