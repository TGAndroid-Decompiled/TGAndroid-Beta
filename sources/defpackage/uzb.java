package defpackage;
public enum uzb extends p0c {
    public uzb() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        qxb qxbVar = zxbVar.m;
        boolean o = kk1Var.o();
        vzb vzbVar = p0c.q0;
        if (o) {
            qxbVar.s();
            zxbVar.c = vzbVar;
            return;
        }
        char d = kk1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        qxbVar.s();
                        qxbVar.e.append(d);
                        zxbVar.c = vzbVar;
                        return;
                    }
                    return;
                }
                zxbVar.l(this);
                qxbVar.s();
                zxbVar.j();
                zxbVar.c = p0c.a;
                return;
            }
            return;
        }
        zxbVar.m(this);
        qxbVar.s();
        qxbVar.e.append((char) 65533);
        zxbVar.c = vzbVar;
    }
}
