package defpackage;
public final class nza implements ngc {
    public final byte a = 1;
    public final e1b b;
    public final int c;
    public final ngc d;
    public final boolean[] e;
    public final ngc f;

    public nza(e1b e1bVar, int i, ngc ngcVar, boolean[] zArr, ngc ngcVar2) {
        this.b = e1bVar;
        this.c = i;
        this.d = ngcVar;
        this.e = zArr;
        this.f = ngcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        ngc ngcVar = this.f;
        boolean[] zArr = this.e;
        ngc ngcVar2 = this.d;
        int i = this.c;
        e1b e1bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    e1bVar.P();
                }
                if (ngcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    ngcVar2.a(str);
                }
                if (ngcVar != null) {
                    ngcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    e1bVar.P();
                }
                if (ngcVar2 != null) {
                    ngcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (ngcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    ngcVar.a(str);
                    return;
                }
                return;
        }
    }

    public nza(e1b e1bVar, boolean[] zArr, int i, ngc ngcVar, ngc ngcVar2) {
        this.b = e1bVar;
        this.e = zArr;
        this.c = i;
        this.d = ngcVar;
        this.f = ngcVar2;
    }
}
