package defpackage;
public enum i6c extends c7c {
    public i6c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        c4c c4cVar = m4cVar.m;
        if (ul1Var.o()) {
            c4cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                x4c x4cVar = c7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            c4cVar.e.append(d);
                            return;
                        }
                    } else {
                        m4cVar.l(this);
                        m4cVar.j();
                        m4cVar.c = x4cVar;
                        return;
                    }
                } else {
                    m4cVar.j();
                    m4cVar.c = x4cVar;
                    return;
                }
            }
            m4cVar.c = c7c.r0;
            return;
        }
        m4cVar.m(this);
        c4cVar.e.append((char) 65533);
    }
}
