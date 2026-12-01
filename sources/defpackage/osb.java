package defpackage;
public final class osb implements vhc {
    public final byte a;
    public final boolean b;
    public final String c;

    public osb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ctb ctbVar = null;
        zsb zsbVar = null;
        String str = this.c;
        boolean z = this.b;
        r0d r0dVar = (r0d) obj;
        switch (b) {
            case 0:
                if (r0dVar != null && z && etb.Dm.add(str)) {
                    dtb dtbVar = etb.I;
                    if (dtbVar != null) {
                        ctbVar = dtbVar.i(false);
                    }
                    if (ctbVar != null && str.equals(ctbVar.o)) {
                        etb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (r0dVar != null && z && etb.Dm.add(str)) {
                    dtb dtbVar2 = etb.I;
                    if (dtbVar2 != null) {
                        zsbVar = dtbVar2.j0;
                    }
                    if (zsbVar != null && str.equals(zsbVar.c)) {
                        etb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
