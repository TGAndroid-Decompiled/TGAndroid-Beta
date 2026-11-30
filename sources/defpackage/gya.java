package defpackage;
public final class gya implements gfc {
    public final byte a = 1;
    public final wza b;
    public final int c;
    public final gfc d;
    public final boolean[] e;
    public final gfc f;

    public gya(wza wzaVar, int i, gfc gfcVar, boolean[] zArr, gfc gfcVar2) {
        this.b = wzaVar;
        this.c = i;
        this.d = gfcVar;
        this.e = zArr;
        this.f = gfcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        gfc gfcVar = this.f;
        boolean[] zArr = this.e;
        gfc gfcVar2 = this.d;
        int i = this.c;
        wza wzaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    wzaVar.P();
                }
                if (gfcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    gfcVar2.a(str);
                }
                if (gfcVar != null) {
                    gfcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    wzaVar.P();
                }
                if (gfcVar2 != null) {
                    gfcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (gfcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    gfcVar.a(str);
                    return;
                }
                return;
        }
    }

    public gya(wza wzaVar, boolean[] zArr, int i, gfc gfcVar, gfc gfcVar2) {
        this.b = wzaVar;
        this.e = zArr;
        this.c = i;
        this.d = gfcVar;
        this.f = gfcVar2;
    }
}
