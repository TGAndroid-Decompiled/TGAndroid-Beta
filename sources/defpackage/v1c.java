package defpackage;
public enum v1c extends q2c {
    public v1c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        qzb qzbVar = a0cVar.m;
        boolean o = kl1Var.o();
        w1c w1cVar = q2c.q0;
        if (o) {
            qzbVar.s();
            a0cVar.c = w1cVar;
            return;
        }
        char d = kl1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        qzbVar.s();
                        qzbVar.e.append(d);
                        a0cVar.c = w1cVar;
                        return;
                    }
                    return;
                }
                a0cVar.l(this);
                qzbVar.s();
                a0cVar.j();
                a0cVar.c = q2c.a;
                return;
            }
            return;
        }
        a0cVar.m(this);
        qzbVar.s();
        qzbVar.e.append((char) 65533);
        a0cVar.c = w1cVar;
    }
}
