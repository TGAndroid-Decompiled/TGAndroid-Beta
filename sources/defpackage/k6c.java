package defpackage;
public enum k6c extends e7c {
    public k6c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        e4c e4cVar = o4cVar.m;
        if (ul1Var.o()) {
            e4cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                z4c z4cVar = e7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            e4cVar.e.append(d);
                            return;
                        }
                    } else {
                        o4cVar.l(this);
                        o4cVar.j();
                        o4cVar.c = z4cVar;
                        return;
                    }
                } else {
                    o4cVar.j();
                    o4cVar.c = z4cVar;
                    return;
                }
            }
            o4cVar.c = e7c.r0;
            return;
        }
        o4cVar.m(this);
        e4cVar.e.append((char) 65533);
    }
}
