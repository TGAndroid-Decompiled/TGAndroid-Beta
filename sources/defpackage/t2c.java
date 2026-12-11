package defpackage;
public enum t2c extends a5c {
    public t2c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.o()) {
            k2cVar.d(false);
            k2cVar.c = a5c.I;
            return;
        }
        k2cVar.h("</");
        k2cVar.c = a5c.f;
    }
}
