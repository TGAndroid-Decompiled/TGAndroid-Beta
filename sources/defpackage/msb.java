package defpackage;
public final class msb implements shc {
    public final byte a;
    public final boolean b;
    public final String c;

    public msb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        atb atbVar = null;
        xsb xsbVar = null;
        String str = this.c;
        boolean z = this.b;
        q0d q0dVar = (q0d) obj;
        switch (b) {
            case 0:
                if (q0dVar != null && z && ctb.Dm.add(str)) {
                    btb btbVar = ctb.I;
                    if (btbVar != null) {
                        atbVar = btbVar.i(false);
                    }
                    if (atbVar != null && str.equals(atbVar.o)) {
                        ctb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (q0dVar != null && z && ctb.Dm.add(str)) {
                    btb btbVar2 = ctb.I;
                    if (btbVar2 != null) {
                        xsbVar = btbVar2.j0;
                    }
                    if (xsbVar != null && str.equals(xsbVar.c)) {
                        ctb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
