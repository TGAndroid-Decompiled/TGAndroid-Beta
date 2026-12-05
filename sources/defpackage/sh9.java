package defpackage;
public final class sh9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final fkc c;

    public sh9(o4b o4bVar, boolean[] zArr, fkc fkcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = fkcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fkc fkcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && fkcVar != null) {
                    zArr[0] = true;
                    fkcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && fkcVar != null) {
                    zArr[0] = true;
                    fkcVar.a(Boolean.TRUE);
                }
                pl.f3(new cl6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && fkcVar != null) {
                    fkcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public sh9(byte b, fkc fkcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = fkcVar;
    }
}
