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
        utb utbVar = null;
        rtb rtbVar = null;
        String str = this.c;
        boolean z = this.b;
        m1d m1dVar = (m1d) obj;
        switch (b) {
            case 0:
                if (m1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar = wtb.I;
                    if (vtbVar != null) {
                        utbVar = vtbVar.i(false);
                    }
                    if (utbVar != null && str.equals(utbVar.o)) {
                        wtb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (m1dVar != null && z && wtb.Dm.add(str)) {
                    vtb vtbVar2 = wtb.I;
                    if (vtbVar2 != null) {
                        rtbVar = vtbVar2.j0;
                    }
                    if (rtbVar != null && str.equals(rtbVar.c)) {
                        wtb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
