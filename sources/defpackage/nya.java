package defpackage;
public final class nya implements rfc {
    public final byte a = 1;
    public final e0b b;
    public final int c;
    public final rfc d;
    public final boolean[] e;
    public final rfc f;

    public nya(e0b e0bVar, int i, rfc rfcVar, boolean[] zArr, rfc rfcVar2) {
        this.b = e0bVar;
        this.c = i;
        this.d = rfcVar;
        this.e = zArr;
        this.f = rfcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        rfc rfcVar = this.f;
        boolean[] zArr = this.e;
        rfc rfcVar2 = this.d;
        int i = this.c;
        e0b e0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    e0bVar.P();
                }
                if (rfcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    rfcVar2.a(str);
                }
                if (rfcVar != null) {
                    rfcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    e0bVar.P();
                }
                if (rfcVar2 != null) {
                    rfcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (rfcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    rfcVar.a(str);
                    return;
                }
                return;
        }
    }

    public nya(e0b e0bVar, boolean[] zArr, int i, rfc rfcVar, rfc rfcVar2) {
        this.b = e0bVar;
        this.e = zArr;
        this.c = i;
        this.d = rfcVar;
        this.f = rfcVar2;
    }
}
