package defpackage;
public final class o5b implements zmc {
    public final byte a = 1;
    public final e7b b;
    public final int c;
    public final zmc d;
    public final boolean[] e;
    public final zmc f;

    public o5b(e7b e7bVar, int i, zmc zmcVar, boolean[] zArr, zmc zmcVar2) {
        this.b = e7bVar;
        this.c = i;
        this.d = zmcVar;
        this.e = zArr;
        this.f = zmcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        zmc zmcVar = this.f;
        boolean[] zArr = this.e;
        zmc zmcVar2 = this.d;
        int i = this.c;
        e7b e7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    e7bVar.P();
                }
                if (zmcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    zmcVar2.a(str);
                }
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    e7bVar.P();
                }
                if (zmcVar2 != null) {
                    zmcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (zmcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    zmcVar.a(str);
                    return;
                }
                return;
        }
    }

    public o5b(e7b e7bVar, boolean[] zArr, int i, zmc zmcVar, zmc zmcVar2) {
        this.b = e7bVar;
        this.e = zArr;
        this.c = i;
        this.d = zmcVar;
        this.f = zmcVar2;
    }
}
