package defpackage;
public final class deb implements vwc {
    public final byte a = 0;
    public final boolean[] b;
    public final vwc c;
    public final cxc d;

    public deb(cxc cxcVar, boolean[] zArr, vwc vwcVar) {
        this.d = cxcVar;
        this.b = zArr;
        this.c = vwcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        cxc cxcVar = this.d;
        vwc vwcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                vwcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                vwcVar.a(str, l);
                if (cxcVar != null) {
                    cxcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public deb(boolean[] zArr, vwc vwcVar, cxc cxcVar) {
        this.b = zArr;
        this.c = vwcVar;
        this.d = cxcVar;
    }
}
