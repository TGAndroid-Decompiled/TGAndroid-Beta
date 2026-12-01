package defpackage;
public final class tf9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final phc c;

    public tf9(f2b f2bVar, boolean[] zArr, phc phcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = phcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        phc phcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && phcVar != null) {
                    zArr[0] = true;
                    phcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && phcVar != null) {
                    zArr[0] = true;
                    phcVar.a(Boolean.TRUE);
                }
                gl.e3(new wj6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && phcVar != null) {
                    phcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public tf9(byte b, phc phcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = phcVar;
    }
}
