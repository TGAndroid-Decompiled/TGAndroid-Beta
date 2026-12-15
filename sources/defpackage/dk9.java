package defpackage;
public final class dk9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final zmc c;

    public dk9(e7b e7bVar, boolean[] zArr, zmc zmcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = zmcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && zmcVar != null) {
                    zArr[0] = true;
                    zmcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && zmcVar != null) {
                    zArr[0] = true;
                    zmcVar.a(Boolean.TRUE);
                }
                bm.g3(new ln6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && zmcVar != null) {
                    zmcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public dk9(byte b, zmc zmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = zmcVar;
    }
}
