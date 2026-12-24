package defpackage;
public final class k7b implements cqc {
    public final byte a = 1;
    public final a9b b;
    public final int c;
    public final cqc d;
    public final boolean[] e;
    public final cqc f;

    public k7b(a9b a9bVar, int i, cqc cqcVar, boolean[] zArr, cqc cqcVar2) {
        this.b = a9bVar;
        this.c = i;
        this.d = cqcVar;
        this.e = zArr;
        this.f = cqcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        cqc cqcVar = this.f;
        boolean[] zArr = this.e;
        cqc cqcVar2 = this.d;
        int i = this.c;
        a9b a9bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    a9bVar.P();
                }
                if (cqcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    cqcVar2.a(str);
                }
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    a9bVar.P();
                }
                if (cqcVar2 != null) {
                    cqcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (cqcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    cqcVar.a(str);
                    return;
                }
                return;
        }
    }

    public k7b(a9b a9bVar, boolean[] zArr, int i, cqc cqcVar, cqc cqcVar2) {
        this.b = a9bVar;
        this.e = zArr;
        this.c = i;
        this.d = cqcVar;
        this.f = cqcVar2;
    }
}
