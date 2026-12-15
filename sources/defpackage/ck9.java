package defpackage;
public final class ck9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final xmc c;

    public ck9(d7b d7bVar, boolean[] zArr, xmc xmcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = xmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xmc xmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && xmcVar != null) {
                    zArr[0] = true;
                    xmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && xmcVar != null) {
                    zArr[0] = true;
                    xmcVar.a(Boolean.TRUE);
                }
                bm.g3(new kn6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && xmcVar != null) {
                    xmcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public ck9(byte b, xmc xmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = xmcVar;
    }
}
