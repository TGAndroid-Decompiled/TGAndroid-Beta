package defpackage;
public final class j5b implements smc {
    public final byte a = 0;
    public final boolean[] b;
    public final smc c;
    public final zmc d;

    public j5b(zmc zmcVar, boolean[] zArr, smc smcVar) {
        this.d = zmcVar;
        this.b = zArr;
        this.c = smcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        zmc zmcVar = this.d;
        smc smcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                smcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                smcVar.a(str, l);
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public j5b(boolean[] zArr, smc smcVar, zmc zmcVar) {
        this.b = zArr;
        this.c = smcVar;
        this.d = zmcVar;
    }
}
