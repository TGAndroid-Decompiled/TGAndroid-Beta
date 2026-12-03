package defpackage;
public enum a2c extends q2c {
    public a2c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        qzb qzbVar = a0cVar.m;
        char d = kl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                l0c l0cVar = q2c.a;
                if (d != '>') {
                    if (d != 65535) {
                        qzbVar.f.append(d);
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
            a0cVar.c = q2c.w0;
            return;
        }
        a0cVar.m(this);
        qzbVar.f.append((char) 65533);
    }
}
