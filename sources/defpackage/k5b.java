package defpackage;
public final class k5b implements qmc {
    public final byte a = 1;
    public final a7b b;
    public final int c;
    public final qmc d;
    public final boolean[] e;
    public final qmc f;

    public k5b(a7b a7bVar, int i, qmc qmcVar, boolean[] zArr, qmc qmcVar2) {
        this.b = a7bVar;
        this.c = i;
        this.d = qmcVar;
        this.e = zArr;
        this.f = qmcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        qmc qmcVar = this.f;
        boolean[] zArr = this.e;
        qmc qmcVar2 = this.d;
        int i = this.c;
        a7b a7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    a7bVar.P();
                }
                if (qmcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    qmcVar2.a(str);
                }
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    a7bVar.P();
                }
                if (qmcVar2 != null) {
                    qmcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (qmcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    qmcVar.a(str);
                    return;
                }
                return;
        }
    }

    public k5b(a7b a7bVar, boolean[] zArr, int i, qmc qmcVar, qmc qmcVar2) {
        this.b = a7bVar;
        this.e = zArr;
        this.c = i;
        this.d = qmcVar;
        this.f = qmcVar2;
    }
}
