package defpackage;
public enum j0c extends p0c {
    public j0c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        kyb kybVar = p0c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            zxbVar.j();
            zxbVar.c = kybVar;
            return;
        }
        zxbVar.j();
        zxbVar.c = kybVar;
    }
}
