package defpackage;
public final class r0b implements shc {
    public final byte a = 1;
    public final i2b b;
    public final int c;
    public final shc d;
    public final boolean[] e;
    public final shc f;

    public r0b(i2b i2bVar, int i, shc shcVar, boolean[] zArr, shc shcVar2) {
        this.b = i2bVar;
        this.c = i;
        this.d = shcVar;
        this.e = zArr;
        this.f = shcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        shc shcVar = this.f;
        boolean[] zArr = this.e;
        shc shcVar2 = this.d;
        int i = this.c;
        i2b i2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    i2bVar.P();
                }
                if (shcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    shcVar2.a(str);
                }
                if (shcVar != null) {
                    shcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    i2bVar.P();
                }
                if (shcVar2 != null) {
                    shcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (shcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    shcVar.a(str);
                    return;
                }
                return;
        }
    }

    public r0b(i2b i2bVar, boolean[] zArr, int i, shc shcVar, shc shcVar2) {
        this.b = i2bVar;
        this.e = zArr;
        this.c = i;
        this.d = shcVar;
        this.f = shcVar2;
    }
}
