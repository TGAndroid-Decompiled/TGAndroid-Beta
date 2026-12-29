package defpackage;
public final class l5b implements nbf {
    public final byte a = 0;
    public final boolean[] b;
    public final nbf c;
    public final ubf d;

    public l5b(ubf ubfVar, boolean[] zArr, nbf nbfVar) {
        this.d = ubfVar;
        this.b = zArr;
        this.c = nbfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        ubf ubfVar = this.d;
        nbf nbfVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                nbfVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                nbfVar.a(str, l);
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public l5b(boolean[] zArr, nbf nbfVar, ubf ubfVar) {
        this.b = zArr;
        this.c = nbfVar;
        this.d = ubfVar;
    }
}
