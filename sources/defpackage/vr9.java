package defpackage;
public final class vr9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final cxc c;

    public vr9(zfb zfbVar, boolean[] zArr, cxc cxcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = cxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cxc cxcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && cxcVar != null) {
                    zArr[0] = true;
                    cxcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && cxcVar != null) {
                    zArr[0] = true;
                    cxcVar.a(Boolean.TRUE);
                }
                cn.h3(new sy6((byte) 18), 220L);
                return;
            default:
                if (!zArr[0] && cxcVar != null) {
                    cxcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public vr9(byte b, cxc cxcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = cxcVar;
    }
}
