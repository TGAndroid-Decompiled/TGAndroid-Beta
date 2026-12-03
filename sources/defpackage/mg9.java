package defpackage;
public final class mg9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final pic c;

    public mg9(b3b b3bVar, boolean[] zArr, pic picVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = picVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pic picVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && picVar != null) {
                    zArr[0] = true;
                    picVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && picVar != null) {
                    zArr[0] = true;
                    picVar.a(Boolean.TRUE);
                }
                ol.e3(new qk6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && picVar != null) {
                    picVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public mg9(byte b, pic picVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = picVar;
    }
}
