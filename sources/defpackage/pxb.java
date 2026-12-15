package defpackage;
public final class pxb implements zmc {
    public final byte a;
    public final boolean b;
    public final String c;

    public pxb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cyb cybVar = null;
        zxb zxbVar = null;
        String str = this.c;
        boolean z = this.b;
        z5d z5dVar = (z5d) obj;
        switch (b) {
            case 0:
                if (z5dVar != null && z && eyb.vm.add(str)) {
                    dyb dybVar = eyb.I;
                    if (dybVar != null) {
                        cybVar = dybVar.i(false);
                    }
                    if (cybVar != null && str.equals(cybVar.o)) {
                        eyb.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (z5dVar != null && z && eyb.vm.add(str)) {
                    dyb dybVar2 = eyb.I;
                    if (dybVar2 != null) {
                        zxbVar = dybVar2.j0;
                    }
                    if (zxbVar != null && str.equals(zxbVar.c)) {
                        eyb.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
