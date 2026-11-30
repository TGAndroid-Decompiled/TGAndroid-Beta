package defpackage;
public final class ld9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final gfc c;

    public ld9(wza wzaVar, boolean[] zArr, gfc gfcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = gfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && gfcVar != null) {
                    zArr[0] = true;
                    gfcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && gfcVar != null) {
                    zArr[0] = true;
                    gfcVar.a(Boolean.TRUE);
                }
                gl.e3(new uh6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && gfcVar != null) {
                    gfcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public ld9(byte b, gfc gfcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = gfcVar;
    }
}
