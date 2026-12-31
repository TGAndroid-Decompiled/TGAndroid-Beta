package defpackage;
public enum m2f extends s3f {
    public m2f() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        n1f n1fVar = s3f.a;
        if (d != '>') {
            if (d != 65535) {
                c1fVar.m(this);
                fl1Var.q();
                c1fVar.c = s3f.a0;
                return;
            }
            c1fVar.l(this);
            c1fVar.c = n1fVar;
            return;
        }
        c1fVar.i.l = true;
        c1fVar.k();
        c1fVar.c = n1fVar;
    }
}
