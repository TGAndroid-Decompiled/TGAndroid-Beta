package defpackage;
public final class m0b implements lhc {
    public final byte a = 0;
    public final boolean[] b;
    public final lhc c;
    public final shc d;

    public m0b(shc shcVar, boolean[] zArr, lhc lhcVar) {
        this.d = shcVar;
        this.b = zArr;
        this.c = lhcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        shc shcVar = this.d;
        lhc lhcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (shcVar != null) {
                    shcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                lhcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                lhcVar.a(str, l);
                if (shcVar != null) {
                    shcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public m0b(boolean[] zArr, lhc lhcVar, shc shcVar) {
        this.b = zArr;
        this.c = lhcVar;
        this.d = shcVar;
    }
}
