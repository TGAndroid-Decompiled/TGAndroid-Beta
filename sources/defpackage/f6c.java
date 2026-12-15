package defpackage;
public enum f6c extends a7c {
    public f6c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        a4c a4cVar = k4cVar.m;
        boolean o = ul1Var.o();
        g6c g6cVar = a7c.q0;
        if (o) {
            a4cVar.s();
            k4cVar.c = g6cVar;
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        a4cVar.s();
                        a4cVar.e.append(d);
                        k4cVar.c = g6cVar;
                        return;
                    }
                    return;
                }
                k4cVar.l(this);
                a4cVar.s();
                k4cVar.j();
                k4cVar.c = a7c.a;
                return;
            }
            return;
        }
        k4cVar.m(this);
        a4cVar.s();
        a4cVar.e.append((char) 65533);
        k4cVar.c = g6cVar;
    }
}
