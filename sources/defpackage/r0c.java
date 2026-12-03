package defpackage;
public enum r0c extends p2c {
    public r0c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            zzbVar.d(false);
            uzb uzbVar = zzbVar.i;
            char i = jl1Var.i();
            uzbVar.getClass();
            uzbVar.y(String.valueOf(i));
            zzbVar.h.append(jl1Var.i());
            zzbVar.a(p2c.Q);
            return;
        }
        zzbVar.h("</");
        zzbVar.c = p2c.L;
    }
}
