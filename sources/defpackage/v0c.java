package defpackage;
public enum v0c extends p2c {
    public v0c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        int[] c = zzbVar.c(null, false);
        if (c == null) {
            zzbVar.f('&');
        } else {
            zzbVar.h(new String(c, 0, c.length));
        }
        zzbVar.c = p2c.a;
    }
}
