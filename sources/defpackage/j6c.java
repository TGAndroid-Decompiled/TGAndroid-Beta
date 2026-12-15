package defpackage;
public enum j6c extends e7c {
    public j6c() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        e4c e4cVar = o4cVar.m;
        boolean o = ul1Var.o();
        k6c k6cVar = e7c.q0;
        if (o) {
            e4cVar.s();
            o4cVar.c = k6cVar;
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        e4cVar.s();
                        e4cVar.e.append(d);
                        o4cVar.c = k6cVar;
                        return;
                    }
                    return;
                }
                o4cVar.l(this);
                e4cVar.s();
                o4cVar.j();
                o4cVar.c = e7c.a;
                return;
            }
            return;
        }
        o4cVar.m(this);
        e4cVar.s();
        e4cVar.e.append((char) 65533);
        o4cVar.c = k6cVar;
    }
}
