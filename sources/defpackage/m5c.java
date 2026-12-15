package defpackage;
public enum m5c extends t6c {
    public m5c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        e5c e5cVar = t6c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                o4c o4cVar = t6c.a;
                if (d != '>') {
                    if (d != 65535) {
                        d4cVar.m(this);
                        ul1Var.q();
                        d4cVar.c = e5cVar;
                        return;
                    }
                    d4cVar.l(this);
                    d4cVar.c = o4cVar;
                    return;
                }
                d4cVar.k();
                d4cVar.c = o4cVar;
                return;
            }
            d4cVar.c = t6c.f0;
            return;
        }
        d4cVar.c = e5cVar;
    }
}
