package defpackage;
public final class n5b implements xmc {
    public final byte a = 1;
    public final d7b b;
    public final int c;
    public final xmc d;
    public final boolean[] e;
    public final xmc f;

    public n5b(d7b d7bVar, int i, xmc xmcVar, boolean[] zArr, xmc xmcVar2) {
        this.b = d7bVar;
        this.c = i;
        this.d = xmcVar;
        this.e = zArr;
        this.f = xmcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        xmc xmcVar = this.f;
        boolean[] zArr = this.e;
        xmc xmcVar2 = this.d;
        int i = this.c;
        d7b d7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    d7bVar.P();
                }
                if (xmcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    xmcVar2.a(str);
                }
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    d7bVar.P();
                }
                if (xmcVar2 != null) {
                    xmcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (xmcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    xmcVar.a(str);
                    return;
                }
                return;
        }
    }

    public n5b(d7b d7bVar, boolean[] zArr, int i, xmc xmcVar, xmc xmcVar2) {
        this.b = d7bVar;
        this.e = zArr;
        this.c = i;
        this.d = xmcVar;
        this.f = xmcVar2;
    }
}
