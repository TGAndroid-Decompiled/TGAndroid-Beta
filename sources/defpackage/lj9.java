package defpackage;
public final class lj9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final d8f c;

    public lj9(o5b o5bVar, boolean[] zArr, d8f d8fVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = d8fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d8f d8fVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && d8fVar != null) {
                    zArr[0] = true;
                    d8fVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && d8fVar != null) {
                    zArr[0] = true;
                    d8fVar.a(Boolean.TRUE);
                }
                nm.i3(new yt6((byte) 17), 220L);
                return;
            default:
                if (!zArr[0] && d8fVar != null) {
                    d8fVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public lj9(byte b, d8f d8fVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = d8fVar;
    }
}
