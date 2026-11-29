package defpackage;
public final class iya implements kfc {
    public final byte a = 0;
    public final boolean[] b;
    public final kfc c;
    public final rfc d;

    public iya(rfc rfcVar, boolean[] zArr, kfc kfcVar) {
        this.d = rfcVar;
        this.b = zArr;
        this.c = kfcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        rfc rfcVar = this.d;
        kfc kfcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (rfcVar != null) {
                    rfcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                kfcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                kfcVar.a(str, l);
                if (rfcVar != null) {
                    rfcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public iya(boolean[] zArr, kfc kfcVar, rfc rfcVar) {
        this.b = zArr;
        this.c = kfcVar;
        this.d = rfcVar;
    }
}
