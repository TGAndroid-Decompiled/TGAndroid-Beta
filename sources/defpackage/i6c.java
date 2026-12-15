package defpackage;
public enum i6c extends e7c {
    public i6c() {
        super("Doctype", 50);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        j6c j6cVar = e7c.p0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    o4cVar.m(this);
                    o4cVar.c = j6cVar;
                    return;
                }
                o4cVar.l(this);
            }
            o4cVar.m(this);
            o4cVar.m.s();
            o4cVar.j();
            o4cVar.c = e7c.a;
            return;
        }
        o4cVar.c = j6cVar;
    }
}
