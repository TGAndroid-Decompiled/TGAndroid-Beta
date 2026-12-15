package defpackage;
public final class gxb implements qmc {
    public final byte a;
    public final boolean b;
    public final String c;

    public gxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        txb txbVar = null;
        qxb qxbVar = null;
        String str = this.c;
        boolean z = this.b;
        n5d n5dVar = (n5d) obj;
        switch (b) {
            case 0:
                if (n5dVar != null && z && vxb.vm.add(str)) {
                    uxb uxbVar = vxb.I;
                    if (uxbVar != null) {
                        txbVar = uxbVar.i(false);
                    }
                    if (txbVar != null && str.equals(txbVar.o)) {
                        vxb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (n5dVar != null && z && vxb.vm.add(str)) {
                    uxb uxbVar2 = vxb.I;
                    if (uxbVar2 != null) {
                        qxbVar = uxbVar2.j0;
                    }
                    if (qxbVar != null && str.equals(qxbVar.c)) {
                        vxb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
