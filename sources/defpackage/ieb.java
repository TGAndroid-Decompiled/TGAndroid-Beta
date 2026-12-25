package defpackage;
public final class ieb implements cxc {
    public final byte a = 1;
    public final zfb b;
    public final int c;
    public final cxc d;
    public final boolean[] e;
    public final cxc f;

    public ieb(zfb zfbVar, int i, cxc cxcVar, boolean[] zArr, cxc cxcVar2) {
        this.b = zfbVar;
        this.c = i;
        this.d = cxcVar;
        this.e = zArr;
        this.f = cxcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        cxc cxcVar = this.f;
        boolean[] zArr = this.e;
        cxc cxcVar2 = this.d;
        int i = this.c;
        zfb zfbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    zfbVar.P();
                }
                if (cxcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    cxcVar2.a(str);
                }
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    zfbVar.P();
                }
                if (cxcVar2 != null) {
                    cxcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (cxcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    cxcVar.a(str);
                    return;
                }
                return;
        }
    }

    public ieb(zfb zfbVar, boolean[] zArr, int i, cxc cxcVar, cxc cxcVar2) {
        this.b = zfbVar;
        this.e = zArr;
        this.c = i;
        this.d = cxcVar;
        this.f = cxcVar2;
    }
}
