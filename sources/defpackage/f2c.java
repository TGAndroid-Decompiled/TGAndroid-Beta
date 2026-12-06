package defpackage;
public enum f2c extends m4c {
    public f2c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            w1cVar.d(false);
            w1cVar.c = m4c.I;
            return;
        }
        w1cVar.h("</");
        w1cVar.c = m4c.f;
    }
}
