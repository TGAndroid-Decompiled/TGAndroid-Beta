package defpackage;
public enum o6c extends e7c {
    public o6c() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        e4c e4cVar = o4cVar.m;
        char d = ul1Var.d();
        if (d != 0) {
            if (d != '\"') {
                z4c z4cVar = e7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        e4cVar.f.append(d);
                        return;
                    }
                    o4cVar.l(this);
                    o4cVar.j();
                    o4cVar.c = z4cVar;
                    return;
                }
                o4cVar.m(this);
                o4cVar.j();
                o4cVar.c = z4cVar;
                return;
            }
            o4cVar.c = e7c.w0;
            return;
        }
        o4cVar.m(this);
        e4cVar.f.append((char) 65533);
    }
}
