package defpackage;
public enum s0c extends q2c {
    public s0c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        if (kl1Var.o()) {
            a0cVar.d(false);
            uzb uzbVar = a0cVar.i;
            char i = kl1Var.i();
            uzbVar.getClass();
            uzbVar.y(String.valueOf(i));
            a0cVar.h.append(kl1Var.i());
            a0cVar.a(q2c.Q);
            return;
        }
        a0cVar.h("</");
        a0cVar.c = q2c.L;
    }
}
