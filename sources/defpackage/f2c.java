package defpackage;
public enum f2c extends q2c {
    public f2c() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        char d = kl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    l0c l0cVar = q2c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            a0cVar.m(this);
                            a0cVar.j();
                            return;
                        }
                        a0cVar.l(this);
                        a0cVar.j();
                        a0cVar.c = l0cVar;
                        return;
                    }
                    a0cVar.m(this);
                    a0cVar.j();
                    a0cVar.c = l0cVar;
                    return;
                }
                a0cVar.m(this);
                a0cVar.c = q2c.B0;
                return;
            }
            a0cVar.m(this);
            a0cVar.c = q2c.A0;
            return;
        }
        a0cVar.c = q2c.z0;
    }
}
