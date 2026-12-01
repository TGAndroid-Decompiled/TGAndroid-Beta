package defpackage;
public final class n0b implements ohc {
    public final byte a = 0;
    public final boolean[] b;
    public final ohc c;
    public final vhc d;

    public n0b(vhc vhcVar, boolean[] zArr, ohc ohcVar) {
        this.d = vhcVar;
        this.b = zArr;
        this.c = ohcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        vhc vhcVar = this.d;
        ohc ohcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (vhcVar != null) {
                    vhcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                ohcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                ohcVar.a(str, l);
                if (vhcVar != null) {
                    vhcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public n0b(boolean[] zArr, ohc ohcVar, vhc vhcVar) {
        this.b = zArr;
        this.c = ohcVar;
        this.d = vhcVar;
    }
}
