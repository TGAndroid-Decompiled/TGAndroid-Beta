package defpackage;
public enum t5c extends a7c {
    public t5c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        l5c l5cVar = a7c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                v4c v4cVar = a7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        k4cVar.m(this);
                        ul1Var.q();
                        k4cVar.c = l5cVar;
                        return;
                    }
                    k4cVar.l(this);
                    k4cVar.c = v4cVar;
                    return;
                }
                k4cVar.k();
                k4cVar.c = v4cVar;
                return;
            }
            k4cVar.c = a7c.f0;
            return;
        }
        k4cVar.c = l5cVar;
    }
}
