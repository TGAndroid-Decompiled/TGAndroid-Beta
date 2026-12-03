package defpackage;
public final class l1b implements qic {
    public final byte a = 1;
    public final c3b b;
    public final int c;
    public final qic d;
    public final boolean[] e;
    public final qic f;

    public l1b(c3b c3bVar, int i, qic qicVar, boolean[] zArr, qic qicVar2) {
        this.b = c3bVar;
        this.c = i;
        this.d = qicVar;
        this.e = zArr;
        this.f = qicVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        qic qicVar = this.f;
        boolean[] zArr = this.e;
        qic qicVar2 = this.d;
        int i = this.c;
        c3b c3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    c3bVar.P();
                }
                if (qicVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    qicVar2.a(str);
                }
                if (qicVar != null) {
                    qicVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    c3bVar.P();
                }
                if (qicVar2 != null) {
                    qicVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (qicVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    qicVar.a(str);
                    return;
                }
                return;
        }
    }

    public l1b(c3b c3bVar, boolean[] zArr, int i, qic qicVar, qic qicVar2) {
        this.b = c3bVar;
        this.e = zArr;
        this.c = i;
        this.d = qicVar;
        this.f = qicVar2;
    }
}
