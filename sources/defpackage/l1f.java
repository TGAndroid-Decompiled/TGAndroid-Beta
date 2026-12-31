package defpackage;
public enum l1f extends s3f {
    public l1f() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        if (fl1Var.o()) {
            c1fVar.d(false);
            c1fVar.c = s3f.L;
            return;
        }
        c1fVar.h("</");
        c1fVar.c = s3f.f;
    }
}
