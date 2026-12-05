package defpackage;
public enum l3c extends f4c {
    public l3c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        g1c g1cVar = p1cVar.m;
        if (jl1Var.o()) {
            g1cVar.e.append(jl1Var.e());
            return;
        }
        char d = jl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                a2c a2cVar = f4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            g1cVar.e.append(d);
                            return;
                        }
                    } else {
                        p1cVar.l(this);
                        p1cVar.j();
                        p1cVar.c = a2cVar;
                        return;
                    }
                } else {
                    p1cVar.j();
                    p1cVar.c = a2cVar;
                    return;
                }
            }
            p1cVar.c = f4c.r0;
            return;
        }
        p1cVar.m(this);
        g1cVar.e.append((char) 65533);
    }
}
