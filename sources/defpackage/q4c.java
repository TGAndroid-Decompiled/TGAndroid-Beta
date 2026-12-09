package defpackage;
public enum q4c extends g5c {
    public q4c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        h2c h2cVar = q2cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                b3c b3cVar = g5c.a;
                if (d != '>') {
                    if (d != 65535) {
                        h2cVar.f.append(d);
                        return;
                    }
                    q2cVar.l(this);
                    q2cVar.j();
                    q2cVar.c = b3cVar;
                    return;
                }
                q2cVar.m(this);
                q2cVar.j();
                q2cVar.c = b3cVar;
                return;
            }
            q2cVar.c = g5c.w0;
            return;
        }
        q2cVar.m(this);
        h2cVar.f.append((char) 65533);
    }
}
