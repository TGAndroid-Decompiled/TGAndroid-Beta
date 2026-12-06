package defpackage;
public enum s3c extends m4c {
    public s3c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        n1c n1cVar = w1cVar.m;
        if (pl1Var.o()) {
            n1cVar.e.append(pl1Var.e());
            return;
        }
        char d = pl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                h2c h2cVar = m4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            n1cVar.e.append(d);
                            return;
                        }
                    } else {
                        w1cVar.l(this);
                        w1cVar.j();
                        w1cVar.c = h2cVar;
                        return;
                    }
                } else {
                    w1cVar.j();
                    w1cVar.c = h2cVar;
                    return;
                }
            }
            w1cVar.c = m4c.r0;
            return;
        }
        w1cVar.m(this);
        n1cVar.e.append((char) 65533);
    }
}
