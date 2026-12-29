package defpackage;
public final class u5b implements ubf {
    public final byte a = 1;
    public final h7b b;
    public final int c;
    public final ubf d;
    public final boolean[] e;
    public final ubf f;

    public u5b(h7b h7bVar, int i, ubf ubfVar, boolean[] zArr, ubf ubfVar2) {
        this.b = h7bVar;
        this.c = i;
        this.d = ubfVar;
        this.e = zArr;
        this.f = ubfVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        ubf ubfVar = this.f;
        boolean[] zArr = this.e;
        ubf ubfVar2 = this.d;
        int i = this.c;
        h7b h7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    h7bVar.P();
                }
                if (ubfVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    ubfVar2.a(str);
                }
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    h7bVar.P();
                }
                if (ubfVar2 != null) {
                    ubfVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (ubfVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    ubfVar.a(str);
                    return;
                }
                return;
        }
    }

    public u5b(h7b h7bVar, boolean[] zArr, int i, ubf ubfVar, ubf ubfVar2) {
        this.b = h7bVar;
        this.e = zArr;
        this.c = i;
        this.d = ubfVar;
        this.f = ubfVar2;
    }
}
