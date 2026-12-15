package defpackage;
public final class f5b implements jmc {
    public final byte a = 0;
    public final boolean[] b;
    public final jmc c;
    public final qmc d;

    public f5b(qmc qmcVar, boolean[] zArr, jmc jmcVar) {
        this.d = qmcVar;
        this.b = zArr;
        this.c = jmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        qmc qmcVar = this.d;
        jmc jmcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                jmcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                jmcVar.a(str, l);
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public f5b(boolean[] zArr, jmc jmcVar, qmc qmcVar) {
        this.b = zArr;
        this.c = jmcVar;
        this.d = qmcVar;
    }
}
