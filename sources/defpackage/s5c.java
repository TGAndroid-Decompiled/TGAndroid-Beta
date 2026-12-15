package defpackage;
public enum s5c extends t6c {
    public s5c() {
        super("Comment", 46);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        s3c s3cVar = d4cVar.n;
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    s3cVar.e.append(ul1Var.g('-', 0));
                    return;
                }
                d4cVar.l(this);
                d4cVar.i();
                d4cVar.c = t6c.a;
                return;
            }
            d4cVar.a(t6c.l0);
            return;
        }
        d4cVar.m(this);
        ul1Var.a();
        s3cVar.e.append((char) 65533);
    }
}
