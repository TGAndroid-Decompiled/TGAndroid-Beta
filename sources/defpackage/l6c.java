package defpackage;
public enum l6c extends a7c {
    public l6c() {
        super("DoctypePublicIdentifier_singleQuoted", 57);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        a4c a4cVar = k4cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\'') {
                v4c v4cVar = a7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        a4cVar.f.append(d);
                        return;
                    }
                    k4cVar.l(this);
                    k4cVar.j();
                    k4cVar.c = v4cVar;
                    return;
                }
                k4cVar.m(this);
                k4cVar.j();
                k4cVar.c = v4cVar;
                return;
            }
            k4cVar.c = a7c.w0;
            return;
        }
        k4cVar.m(this);
        a4cVar.f.append((char) 65533);
    }
}
