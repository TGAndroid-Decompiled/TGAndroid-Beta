package defpackage;
public enum r3c extends m4c {
    public r3c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        n1c n1cVar = w1cVar.m;
        boolean o = pl1Var.o();
        s3c s3cVar = m4c.q0;
        if (o) {
            n1cVar.s();
            w1cVar.c = s3cVar;
            return;
        }
        char d = pl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        n1cVar.s();
                        n1cVar.e.append(d);
                        w1cVar.c = s3cVar;
                        return;
                    }
                    return;
                }
                w1cVar.l(this);
                n1cVar.s();
                w1cVar.j();
                w1cVar.c = m4c.a;
                return;
            }
            return;
        }
        w1cVar.m(this);
        n1cVar.s();
        n1cVar.e.append((char) 65533);
        w1cVar.c = s3cVar;
    }
}
