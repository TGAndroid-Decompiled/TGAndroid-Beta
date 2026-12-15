package defpackage;
public enum g6c extends a7c {
    public g6c() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        a4c a4cVar = k4cVar.m;
        if (ul1Var.o()) {
            a4cVar.e.append(ul1Var.e());
            return;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != ' ') {
                v4c v4cVar = a7c.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            a4cVar.e.append(d);
                            return;
                        }
                    } else {
                        k4cVar.l(this);
                        k4cVar.j();
                        k4cVar.c = v4cVar;
                        return;
                    }
                } else {
                    k4cVar.j();
                    k4cVar.c = v4cVar;
                    return;
                }
            }
            k4cVar.c = a7c.r0;
            return;
        }
        k4cVar.m(this);
        a4cVar.e.append((char) 65533);
    }
}
