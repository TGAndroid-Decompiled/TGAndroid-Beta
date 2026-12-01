package defpackage;
public final class o0b implements phc {
    public final byte a = 1;
    public final f2b b;
    public final int c;
    public final phc d;
    public final boolean[] e;
    public final phc f;

    public o0b(f2b f2bVar, int i, phc phcVar, boolean[] zArr, phc phcVar2) {
        this.b = f2bVar;
        this.c = i;
        this.d = phcVar;
        this.e = zArr;
        this.f = phcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        phc phcVar = this.f;
        boolean[] zArr = this.e;
        phc phcVar2 = this.d;
        int i = this.c;
        f2b f2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    f2bVar.P();
                }
                if (phcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    phcVar2.a(str);
                }
                if (phcVar != null) {
                    phcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    f2bVar.P();
                }
                if (phcVar2 != null) {
                    phcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (phcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    phcVar.a(str);
                    return;
                }
                return;
        }
    }

    public o0b(f2b f2bVar, boolean[] zArr, int i, phc phcVar, phc phcVar2) {
        this.b = f2bVar;
        this.e = zArr;
        this.c = i;
        this.d = phcVar;
        this.f = phcVar2;
    }
}
