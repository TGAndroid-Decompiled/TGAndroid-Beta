package defpackage;
public enum r2f extends s3f {
    public r2f() {
        super("Comment", 46);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        s0f s0fVar = c1fVar.n;
        char i = fl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    s0fVar.e.append(fl1Var.g('-', 0));
                    return;
                }
                c1fVar.l(this);
                c1fVar.i();
                c1fVar.c = s3f.a;
                return;
            }
            c1fVar.a(s3f.o0);
            return;
        }
        c1fVar.m(this);
        fl1Var.a();
        s0fVar.e.append((char) 65533);
    }
}
