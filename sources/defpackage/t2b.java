package defpackage;
public final class t2b implements yjc {
    public final byte a = 0;
    public final boolean[] b;
    public final yjc c;
    public final fkc d;

    public t2b(fkc fkcVar, boolean[] zArr, yjc yjcVar) {
        this.d = fkcVar;
        this.b = zArr;
        this.c = yjcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        fkc fkcVar = this.d;
        yjc yjcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (fkcVar != null) {
                    fkcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                yjcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                yjcVar.a(str, l);
                if (fkcVar != null) {
                    fkcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public t2b(boolean[] zArr, yjc yjcVar, fkc fkcVar) {
        this.b = zArr;
        this.c = yjcVar;
        this.d = fkcVar;
    }
}
