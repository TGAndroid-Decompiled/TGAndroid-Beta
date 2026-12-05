package defpackage;
public enum j3c extends f4c {
    public j3c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k3c k3cVar = f4c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    p1cVar.m(this);
                    p1cVar.c = k3cVar;
                    return;
                }
                p1cVar.l(this);
            }
            p1cVar.m(this);
            p1cVar.m.s();
            p1cVar.j();
            p1cVar.c = f4c.a;
            return;
        }
        p1cVar.c = k3cVar;
    }
}
