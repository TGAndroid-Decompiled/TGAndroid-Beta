package defpackage;
public final class h3b implements mkc {
    public final byte a = 1;
    public final x4b b;
    public final int c;
    public final mkc d;
    public final boolean[] e;
    public final mkc f;

    public h3b(x4b x4bVar, int i, mkc mkcVar, boolean[] zArr, mkc mkcVar2) {
        this.b = x4bVar;
        this.c = i;
        this.d = mkcVar;
        this.e = zArr;
        this.f = mkcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        mkc mkcVar = this.f;
        boolean[] zArr = this.e;
        mkc mkcVar2 = this.d;
        int i = this.c;
        x4b x4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    x4bVar.P();
                }
                if (mkcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    mkcVar2.a(str);
                }
                if (mkcVar != null) {
                    mkcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    x4bVar.P();
                }
                if (mkcVar2 != null) {
                    mkcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (mkcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    mkcVar.a(str);
                    return;
                }
                return;
        }
    }

    public h3b(x4b x4bVar, boolean[] zArr, int i, mkc mkcVar, mkc mkcVar2) {
        this.b = x4bVar;
        this.e = zArr;
        this.c = i;
        this.d = mkcVar;
        this.f = mkcVar2;
    }
}
