package defpackage;
public final class c3b implements fkc {
    public final byte a = 0;
    public final boolean[] b;
    public final fkc c;
    public final mkc d;

    public c3b(mkc mkcVar, boolean[] zArr, fkc fkcVar) {
        this.d = mkcVar;
        this.b = zArr;
        this.c = fkcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        mkc mkcVar = this.d;
        fkc fkcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                fkcVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                fkcVar.a(str, l);
                if (mkcVar != null) {
                    mkcVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public c3b(boolean[] zArr, fkc fkcVar, mkc mkcVar) {
        this.b = zArr;
        this.c = fkcVar;
        this.d = mkcVar;
    }
}
