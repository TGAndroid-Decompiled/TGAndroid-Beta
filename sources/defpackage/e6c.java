package defpackage;
public enum e6c extends e7c {
    public e6c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        d4c d4cVar = o4cVar.n;
        char d = ul1Var.d();
        d6c d6cVar = e7c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = d4cVar.e;
                    sb.append('-');
                    sb.append(d);
                    o4cVar.c = d6cVar;
                    return;
                }
                o4cVar.l(this);
                o4cVar.i();
                o4cVar.c = e7c.a;
                return;
            }
            o4cVar.c = e7c.m0;
            return;
        }
        o4cVar.m(this);
        StringBuilder sb2 = d4cVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        o4cVar.c = d6cVar;
    }
}
