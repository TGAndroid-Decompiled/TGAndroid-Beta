package defpackage;
public final class i5b implements qmc {
    public final byte a = 0;
    public final boolean[] b;
    public final qmc c;
    public final xmc d;

    public i5b(xmc xmcVar, boolean[] zArr, qmc qmcVar) {
        this.d = xmcVar;
        this.b = zArr;
        this.c = qmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        xmc xmcVar = this.d;
        qmc qmcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                qmcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                qmcVar.a(str, l);
                if (xmcVar != null) {
                    xmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public i5b(boolean[] zArr, qmc qmcVar, xmc xmcVar) {
        this.b = zArr;
        this.c = qmcVar;
        this.d = xmcVar;
    }
}
