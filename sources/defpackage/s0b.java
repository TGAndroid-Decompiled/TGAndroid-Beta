package defpackage;
public final class s0b implements vhc {
    public final byte a = 1;
    public final j2b b;
    public final int c;
    public final vhc d;
    public final boolean[] e;
    public final vhc f;

    public s0b(j2b j2bVar, int i, vhc vhcVar, boolean[] zArr, vhc vhcVar2) {
        this.b = j2bVar;
        this.c = i;
        this.d = vhcVar;
        this.e = zArr;
        this.f = vhcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        vhc vhcVar = this.f;
        boolean[] zArr = this.e;
        vhc vhcVar2 = this.d;
        int i = this.c;
        j2b j2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    j2bVar.P();
                }
                if (vhcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    vhcVar2.a(str);
                }
                if (vhcVar != null) {
                    vhcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    j2bVar.P();
                }
                if (vhcVar2 != null) {
                    vhcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (vhcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    vhcVar.a(str);
                    return;
                }
                return;
        }
    }

    public s0b(j2b j2bVar, boolean[] zArr, int i, vhc vhcVar, vhc vhcVar2) {
        this.b = j2bVar;
        this.e = zArr;
        this.c = i;
        this.d = vhcVar;
        this.f = vhcVar2;
    }
}
