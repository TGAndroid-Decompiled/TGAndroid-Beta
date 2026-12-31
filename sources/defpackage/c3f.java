package defpackage;
public enum c3f extends s3f {
    public c3f() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        t0f t0fVar = c1fVar.m;
        char d = fl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                n1f n1fVar = s3f.a;
                if (d != '>') {
                    if (d != 65535) {
                        t0fVar.f.append(d);
                        return;
                    }
                    c1fVar.l(this);
                    c1fVar.j();
                    c1fVar.c = n1fVar;
                    return;
                }
                c1fVar.m(this);
                c1fVar.j();
                c1fVar.c = n1fVar;
                return;
            }
            c1fVar.c = s3f.z0;
            return;
        }
        c1fVar.m(this);
        t0fVar.f.append((char) 65533);
    }
}
