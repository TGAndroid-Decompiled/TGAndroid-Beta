package defpackage;
public enum t8c extends t9c {
    public t8c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        t6c t6cVar = d7cVar.n;
        char d = rl1Var.d();
        s8c s8cVar = t9c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = t6cVar.e;
                    sb.append('-');
                    sb.append(d);
                    d7cVar.c = s8cVar;
                    return;
                }
                d7cVar.l(this);
                d7cVar.i();
                d7cVar.c = t9c.a;
                return;
            }
            d7cVar.c = t9c.m0;
            return;
        }
        d7cVar.m(this);
        StringBuilder sb2 = t6cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        d7cVar.c = s8cVar;
    }
}
