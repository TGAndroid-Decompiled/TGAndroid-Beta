package defpackage;
public final class te9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ngc c;

    public te9(e1b e1bVar, boolean[] zArr, ngc ngcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = ngcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ngc ngcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && ngcVar != null) {
                    zArr[0] = true;
                    ngcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && ngcVar != null) {
                    zArr[0] = true;
                    ngcVar.a(Boolean.TRUE);
                }
                hl.e3(new zi6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && ngcVar != null) {
                    ngcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public te9(byte b, ngc ngcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = ngcVar;
    }
}
