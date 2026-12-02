package defpackage;
public final class htb implements qic {
    public final byte a;
    public final boolean b;
    public final String c;

    public htb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vtb vtbVar = null;
        rtb rtbVar = null;
        String str = this.c;
        boolean z = this.b;
        m1d m1dVar = (m1d) obj;
        switch (b) {
            case 0:
                if (m1dVar != null && z && xtb.Dm.add(str)) {
                    wtb wtbVar = xtb.I;
                    if (wtbVar != null) {
                        vtbVar = wtbVar.i(false);
                    }
                    if (vtbVar != null && str.equals(vtbVar.o)) {
                        xtb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (m1dVar != null && z && xtb.Dm.add(str)) {
                    wtb wtbVar2 = xtb.I;
                    if (wtbVar2 != null) {
                        rtbVar = wtbVar2.j0;
                    }
                    if (rtbVar != null && str.equals(rtbVar.c)) {
                        xtb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
