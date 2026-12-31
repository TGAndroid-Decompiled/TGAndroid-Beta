package defpackage;
public enum t2f extends s3f {
    public t2f() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        s0f s0fVar = c1fVar.n;
        char d = fl1Var.d();
        r2f r2fVar = s3f.n0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    n1f n1fVar = s3f.a;
                    if (d != '>') {
                        if (d != 65535) {
                            c1fVar.m(this);
                            StringBuilder sb = s0fVar.e;
                            sb.append("--");
                            sb.append(d);
                            c1fVar.c = r2fVar;
                            return;
                        }
                        c1fVar.l(this);
                        c1fVar.i();
                        c1fVar.c = n1fVar;
                        return;
                    }
                    c1fVar.i();
                    c1fVar.c = n1fVar;
                    return;
                }
                c1fVar.m(this);
                s0fVar.e.append('-');
                return;
            }
            c1fVar.m(this);
            c1fVar.c = s3f.q0;
            return;
        }
        c1fVar.m(this);
        StringBuilder sb2 = s0fVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        c1fVar.c = r2fVar;
    }
}
