package defpackage;
public enum s8c extends t9c {
    public s8c() {
        super("Comment", 46);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    t6cVar.e.append(rl1Var.g('-', 0));
                    return;
                }
                d7cVar.l(this);
                d7cVar.i();
                d7cVar.c = t9c.a;
                return;
            }
            d7cVar.a(t9c.l0);
            return;
        }
        d7cVar.m(this);
        rl1Var.a();
        t6cVar.e.append((char) 65533);
    }
}
