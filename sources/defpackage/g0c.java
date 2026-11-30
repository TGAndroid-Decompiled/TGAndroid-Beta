package defpackage;
public enum g0c extends p0c {
    public g0c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        qxb qxbVar = zxbVar.m;
        char d = kk1Var.d();
        if (d != 0) {
            if (d != '\"') {
                kyb kybVar = p0c.a;
                if (d != '>') {
                    if (d != 65535) {
                        qxbVar.g.append(d);
                        return;
                    }
                    zxbVar.l(this);
                    zxbVar.j();
                    zxbVar.c = kybVar;
                    return;
                }
                zxbVar.m(this);
                zxbVar.j();
                zxbVar.c = kybVar;
                return;
            }
            zxbVar.c = p0c.C0;
            return;
        }
        zxbVar.m(this);
        qxbVar.g.append((char) 65533);
    }
}
