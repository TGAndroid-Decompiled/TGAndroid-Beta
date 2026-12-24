package defpackage;
public final class bm9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final cqc c;

    public bm9(a9b a9bVar, boolean[] zArr, cqc cqcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = cqcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cqc cqcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && cqcVar != null) {
                    zArr[0] = true;
                    cqcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && cqcVar != null) {
                    zArr[0] = true;
                    cqcVar.a(Boolean.TRUE);
                }
                bm.h3(new ft6((byte) 18), 220L);
                return;
            default:
                if (!zArr[0] && cqcVar != null) {
                    cqcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public bm9(byte b, cqc cqcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = cqcVar;
    }
}
