package defpackage;
public final class kdb implements yvc {
    public final byte a = 1;
    public final afb b;
    public final int c;
    public final yvc d;
    public final boolean[] e;
    public final yvc f;

    public kdb(afb afbVar, int i, yvc yvcVar, boolean[] zArr, yvc yvcVar2) {
        this.b = afbVar;
        this.c = i;
        this.d = yvcVar;
        this.e = zArr;
        this.f = yvcVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        yvc yvcVar = this.f;
        boolean[] zArr = this.e;
        yvc yvcVar2 = this.d;
        int i = this.c;
        afb afbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    afbVar.P();
                }
                if (yvcVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    yvcVar2.a(str);
                }
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    afbVar.P();
                }
                if (yvcVar2 != null) {
                    yvcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (yvcVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    yvcVar.a(str);
                    return;
                }
                return;
        }
    }

    public kdb(afb afbVar, boolean[] zArr, int i, yvc yvcVar, yvc yvcVar2) {
        this.b = afbVar;
        this.e = zArr;
        this.c = i;
        this.d = yvcVar;
        this.f = yvcVar2;
    }
}
