package defpackage;
public final class bfb implements qhe {
    public final byte a = 1;
    public final sgb b;
    public final int c;
    public final qhe d;
    public final boolean[] e;
    public final qhe f;

    public bfb(sgb sgbVar, int i, qhe qheVar, boolean[] zArr, qhe qheVar2) {
        this.b = sgbVar;
        this.c = i;
        this.d = qheVar;
        this.e = zArr;
        this.f = qheVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        qhe qheVar = this.f;
        boolean[] zArr = this.e;
        qhe qheVar2 = this.d;
        int i = this.c;
        sgb sgbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    sgbVar.P();
                }
                if (qheVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    qheVar2.a(str);
                }
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    sgbVar.P();
                }
                if (qheVar2 != null) {
                    qheVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (qheVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    qheVar.a(str);
                    return;
                }
                return;
        }
    }

    public bfb(sgb sgbVar, boolean[] zArr, int i, qhe qheVar, qhe qheVar2) {
        this.b = sgbVar;
        this.e = zArr;
        this.c = i;
        this.d = qheVar;
        this.f = qheVar2;
    }
}
