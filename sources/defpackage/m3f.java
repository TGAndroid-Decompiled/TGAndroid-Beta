package defpackage;
public enum m3f extends s3f {
    public m3f() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        char d = fl1Var.d();
        n1f n1fVar = s3f.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            c1fVar.j();
            c1fVar.c = n1fVar;
            return;
        }
        c1fVar.j();
        c1fVar.c = n1fVar;
    }
}
