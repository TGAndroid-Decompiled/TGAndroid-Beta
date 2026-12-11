package defpackage;
public enum u4c extends a5c {
    public u4c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        char d = rl1Var.d();
        v2c v2cVar = a5c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            k2cVar.j();
            k2cVar.c = v2cVar;
            return;
        }
        k2cVar.j();
        k2cVar.c = v2cVar;
    }
}
