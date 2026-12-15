package defpackage;
public final class nxb implements xmc {
    public final byte a;
    public final boolean b;
    public final String c;

    public nxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ayb aybVar = null;
        xxb xxbVar = null;
        String str = this.c;
        boolean z = this.b;
        x5d x5dVar = (x5d) obj;
        switch (b) {
            case 0:
                if (x5dVar != null && z && cyb.vm.add(str)) {
                    byb bybVar = cyb.I;
                    if (bybVar != null) {
                        aybVar = bybVar.i(false);
                    }
                    if (aybVar != null && str.equals(aybVar.o)) {
                        cyb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (x5dVar != null && z && cyb.vm.add(str)) {
                    byb bybVar2 = cyb.I;
                    if (bybVar2 != null) {
                        xxbVar = bybVar2.j0;
                    }
                    if (xxbVar != null && str.equals(xxbVar.c)) {
                        cyb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
