package defpackage;
public enum r1c extends p2c {
    public r1c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(zzb zzbVar, jl1 jl1Var) {
        int[] c = zzbVar.c(null, false);
        if (c == null) {
            zzbVar.f('&');
        } else {
            zzbVar.h(new String(c, 0, c.length));
        }
        zzbVar.c = p2c.c;
    }
}
