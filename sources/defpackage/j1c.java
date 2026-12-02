package defpackage;
public enum j1c extends q2c {
    public j1c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        b1c b1cVar = q2c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                l0c l0cVar = q2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        a0cVar.m(this);
                        jl1Var.q();
                        a0cVar.c = b1cVar;
                        return;
                    }
                    a0cVar.l(this);
                    a0cVar.c = l0cVar;
                    return;
                }
                a0cVar.k();
                a0cVar.c = l0cVar;
                return;
            }
            a0cVar.c = q2c.f0;
            return;
        }
        a0cVar.c = b1cVar;
    }
}
