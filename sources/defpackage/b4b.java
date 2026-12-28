package defpackage;
public final class b4b implements d8f {
    public final byte a = 1;
    public final o5b b;
    public final int c;
    public final d8f d;
    public final boolean[] e;
    public final d8f f;

    public b4b(o5b o5bVar, int i, d8f d8fVar, boolean[] zArr, d8f d8fVar2) {
        this.b = o5bVar;
        this.c = i;
        this.d = d8fVar;
        this.e = zArr;
        this.f = d8fVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        d8f d8fVar = this.f;
        boolean[] zArr = this.e;
        d8f d8fVar2 = this.d;
        int i = this.c;
        o5b o5bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    o5bVar.P();
                }
                if (d8fVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    d8fVar2.a(str);
                }
                if (d8fVar != null) {
                    d8fVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    o5bVar.P();
                }
                if (d8fVar2 != null) {
                    d8fVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (d8fVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    d8fVar.a(str);
                    return;
                }
                return;
        }
    }

    public b4b(o5b o5bVar, boolean[] zArr, int i, d8f d8fVar, d8f d8fVar2) {
        this.b = o5bVar;
        this.e = zArr;
        this.c = i;
        this.d = d8fVar;
        this.f = d8fVar2;
    }
}
