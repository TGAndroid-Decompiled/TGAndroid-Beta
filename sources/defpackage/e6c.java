package defpackage;
public enum e6c extends a7c {
    public e6c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        f6c f6cVar = a7c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    k4cVar.m(this);
                    k4cVar.c = f6cVar;
                    return;
                }
                k4cVar.l(this);
            }
            k4cVar.m(this);
            k4cVar.m.s();
            k4cVar.j();
            k4cVar.c = a7c.a;
            return;
        }
        k4cVar.c = f6cVar;
    }
}
