package defpackage;
public final class v7c implements kyc {
    public final byte a;
    public final boolean b;
    public final String c;

    public v7c(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j8c j8cVar = null;
        g8c g8cVar = null;
        String str = this.c;
        boolean z = this.b;
        xid xidVar = (xid) obj;
        switch (b) {
            case 0:
                if (xidVar != null && z && l8c.vm.add(str)) {
                    k8c k8cVar = l8c.I;
                    if (k8cVar != null) {
                        j8cVar = k8cVar.i(false);
                    }
                    if (j8cVar != null && str.equals(j8cVar.o)) {
                        l8c.t1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (xidVar != null && z && l8c.vm.add(str)) {
                    k8c k8cVar2 = l8c.I;
                    if (k8cVar2 != null) {
                        g8cVar = k8cVar2.m0;
                    }
                    if (g8cVar != null && str.equals(g8cVar.c)) {
                        l8c.t1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
