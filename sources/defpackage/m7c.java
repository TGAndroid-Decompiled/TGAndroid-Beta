package defpackage;
public enum m7c extends t9c {
    public m7c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            d7cVar.d(false);
            d7cVar.c = t9c.I;
            return;
        }
        d7cVar.h("</");
        d7cVar.c = t9c.f;
    }
}
