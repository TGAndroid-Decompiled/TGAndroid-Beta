package defpackage;
public final class dr9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final yvc c;

    public dr9(afb afbVar, boolean[] zArr, yvc yvcVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = yvcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yvc yvcVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && yvcVar != null) {
                    zArr[0] = true;
                    yvcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && yvcVar != null) {
                    zArr[0] = true;
                    yvcVar.a(Boolean.TRUE);
                }
                cm.g3(new us6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && yvcVar != null) {
                    yvcVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public dr9(byte b, yvc yvcVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = yvcVar;
    }
}
