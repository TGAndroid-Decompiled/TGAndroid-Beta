package defpackage;
public enum v1c extends q2c {
    public v1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        rzb rzbVar = a0cVar.m;
        boolean o = jl1Var.o();
        w1c w1cVar = q2c.q0;
        if (o) {
            rzbVar.s();
            a0cVar.c = w1cVar;
            return;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        rzbVar.s();
                        rzbVar.e.append(d);
                        a0cVar.c = w1cVar;
                        return;
                    }
                    return;
                }
                a0cVar.l(this);
                rzbVar.s();
                a0cVar.j();
                a0cVar.c = q2c.a;
                return;
            }
            return;
        }
        a0cVar.m(this);
        rzbVar.s();
        rzbVar.e.append((char) 65533);
        a0cVar.c = w1cVar;
    }
}
