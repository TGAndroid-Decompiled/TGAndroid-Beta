package defpackage;
public final class q5b implements cnc {
    public final byte a = 1;
    public final g7b b;
    public final int c;
    public final cnc d;
    public final boolean[] e;
    public final cnc f;

    public q5b(g7b g7bVar, int i, cnc cncVar, boolean[] zArr, cnc cncVar2) {
        this.b = g7bVar;
        this.c = i;
        this.d = cncVar;
        this.e = zArr;
        this.f = cncVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        cnc cncVar = this.f;
        boolean[] zArr = this.e;
        cnc cncVar2 = this.d;
        int i = this.c;
        g7b g7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    g7bVar.P();
                }
                if (cncVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    cncVar2.a(str);
                }
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    g7bVar.P();
                }
                if (cncVar2 != null) {
                    cncVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (cncVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    cncVar.a(str);
                    return;
                }
                return;
        }
    }

    public q5b(g7b g7bVar, boolean[] zArr, int i, cnc cncVar, cnc cncVar2) {
        this.b = g7bVar;
        this.e = zArr;
        this.c = i;
        this.d = cncVar;
        this.f = cncVar2;
    }
}
