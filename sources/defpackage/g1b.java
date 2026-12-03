package defpackage;
public final class g1b implements jic {
    public final byte a = 0;
    public final boolean[] b;
    public final jic c;
    public final qic d;

    public g1b(qic qicVar, boolean[] zArr, jic jicVar) {
        this.d = qicVar;
        this.b = zArr;
        this.c = jicVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        qic qicVar = this.d;
        jic jicVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (qicVar != null) {
                    qicVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                jicVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                jicVar.a(str, l);
                if (qicVar != null) {
                    qicVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public g1b(boolean[] zArr, jic jicVar, qic qicVar) {
        this.b = zArr;
        this.c = jicVar;
        this.d = qicVar;
    }
}
