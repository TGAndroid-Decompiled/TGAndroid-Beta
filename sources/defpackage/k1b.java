package defpackage;
public final class k1b implements pic {
    public final byte a = 1;
    public final b3b b;
    public final int c;
    public final pic d;
    public final boolean[] e;
    public final pic f;

    public k1b(b3b b3bVar, int i, pic picVar, boolean[] zArr, pic picVar2) {
        this.b = b3bVar;
        this.c = i;
        this.d = picVar;
        this.e = zArr;
        this.f = picVar2;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        String str = "failed";
        pic picVar = this.f;
        boolean[] zArr = this.e;
        pic picVar2 = this.d;
        int i = this.c;
        b3b b3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    b3bVar.P();
                }
                if (picVar2 != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    picVar2.a(str);
                }
                if (picVar != null) {
                    picVar.a(Boolean.TRUE);
                    return;
                }
                return;
            default:
                if (i > 0) {
                    b3bVar.P();
                }
                if (picVar2 != null) {
                    picVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (picVar != null) {
                    if (bool.booleanValue()) {
                        str = "paid";
                    }
                    picVar.a(str);
                    return;
                }
                return;
        }
    }

    public k1b(b3b b3bVar, boolean[] zArr, int i, pic picVar, pic picVar2) {
        this.b = b3bVar;
        this.e = zArr;
        this.c = i;
        this.d = picVar;
        this.f = picVar2;
    }
}
