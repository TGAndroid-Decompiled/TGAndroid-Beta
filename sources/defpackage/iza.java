package defpackage;
public final class iza implements ggc {
    public final byte a = 0;
    public final boolean[] b;
    public final ggc c;
    public final ngc d;

    public iza(ngc ngcVar, boolean[] zArr, ggc ggcVar) {
        this.d = ngcVar;
        this.b = zArr;
        this.c = ggcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        ngc ngcVar = this.d;
        ggc ggcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                ggcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                ggcVar.a(str, l);
                if (ngcVar != null) {
                    ngcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public iza(boolean[] zArr, ggc ggcVar, ngc ngcVar) {
        this.b = zArr;
        this.c = ggcVar;
        this.d = ngcVar;
    }
}
