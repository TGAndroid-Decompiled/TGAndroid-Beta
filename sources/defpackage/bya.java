package defpackage;
public final class bya implements zec {
    public final byte a = 0;
    public final boolean[] b;
    public final zec c;
    public final gfc d;

    public bya(gfc gfcVar, boolean[] zArr, zec zecVar) {
        this.d = gfcVar;
        this.b = zArr;
        this.c = zecVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        gfc gfcVar = this.d;
        zec zecVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                zecVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                zecVar.a(str, l);
                if (gfcVar != null) {
                    gfcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public bya(boolean[] zArr, zec zecVar, gfc gfcVar) {
        this.b = zArr;
        this.c = zecVar;
        this.d = gfcVar;
    }
}
