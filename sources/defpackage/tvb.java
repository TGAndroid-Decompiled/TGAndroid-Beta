package defpackage;
public final class tvb implements xkc {
    public final byte a;
    public final boolean b;
    public final String c;

    public tvb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hwb hwbVar = null;
        dwb dwbVar = null;
        String str = this.c;
        boolean z = this.b;
        u3d u3dVar = (u3d) obj;
        switch (b) {
            case 0:
                if (u3dVar != null && z && jwb.Bm.add(str)) {
                    iwb iwbVar = jwb.I;
                    if (iwbVar != null) {
                        hwbVar = iwbVar.i(false);
                    }
                    if (hwbVar != null && str.equals(hwbVar.o)) {
                        jwb.u1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (u3dVar != null && z && jwb.Bm.add(str)) {
                    iwb iwbVar2 = jwb.I;
                    if (iwbVar2 != null) {
                        dwbVar = iwbVar2.j0;
                    }
                    if (dwbVar != null && str.equals(dwbVar.c)) {
                        jwb.u1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
