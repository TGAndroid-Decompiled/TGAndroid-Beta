package defpackage;
public enum l3f extends s3f {
    public l3f() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            n1f n1fVar = s3f.a;
            if (d != '>') {
                if (d != 65535) {
                    c1fVar.m(this);
                    c1fVar.c = s3f.G0;
                    return;
                }
                c1fVar.l(this);
                c1fVar.j();
                c1fVar.c = n1fVar;
                return;
            }
            c1fVar.j();
            c1fVar.c = n1fVar;
        }
    }
}
