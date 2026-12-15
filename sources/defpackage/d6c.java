package defpackage;
public enum d6c extends e7c {
    public d6c() {
        super("Comment", 46);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        d4c d4cVar = o4cVar.n;
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    d4cVar.e.append(ul1Var.g('-', 0));
                    return;
                }
                o4cVar.l(this);
                o4cVar.i();
                o4cVar.c = e7c.a;
                return;
            }
            o4cVar.a(e7c.l0);
            return;
        }
        o4cVar.m(this);
        ul1Var.a();
        d4cVar.e.append((char) 65533);
    }
}
