package defpackage;
public final class kqb implements rfc {
    public final byte a;
    public final boolean b;
    public final String c;

    public kqb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zqb zqbVar = null;
        vqb vqbVar = null;
        String str = this.c;
        boolean z = this.b;
        fyc fycVar = (fyc) obj;
        switch (b) {
            case 0:
                if (fycVar != null && z && brb.Dm.add(str)) {
                    arb arbVar = brb.I;
                    if (arbVar != null) {
                        zqbVar = arbVar.i(false);
                    }
                    if (zqbVar != null && str.equals(zqbVar.o)) {
                        brb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (fycVar != null && z && brb.Dm.add(str)) {
                    arb arbVar2 = brb.I;
                    if (arbVar2 != null) {
                        vqbVar = arbVar2.j0;
                    }
                    if (vqbVar != null && str.equals(vqbVar.c)) {
                        brb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
