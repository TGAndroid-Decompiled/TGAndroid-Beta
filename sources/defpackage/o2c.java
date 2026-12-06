package defpackage;
public enum o2c extends m4c {
    public o2c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(w1c w1cVar, pl1 pl1Var) {
        if (pl1Var.o()) {
            w1cVar.d(false);
            r1c r1cVar = w1cVar.i;
            char i = pl1Var.i();
            r1cVar.getClass();
            r1cVar.y(String.valueOf(i));
            w1cVar.h.append(pl1Var.i());
            w1cVar.a(m4c.Q);
            return;
        }
        w1cVar.h("</");
        w1cVar.c = m4c.L;
    }
}
