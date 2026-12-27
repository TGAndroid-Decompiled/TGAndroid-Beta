package defpackage;
public final class ps9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final qhe c;

    public ps9(sgb sgbVar, boolean[] zArr, qhe qheVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = qheVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qhe qheVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && qheVar != null) {
                    zArr[0] = true;
                    qheVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && qheVar != null) {
                    zArr[0] = true;
                    qheVar.a(Boolean.TRUE);
                }
                an.i3(new w07((byte) 17), 220L);
                return;
            default:
                if (!zArr[0] && qheVar != null) {
                    qheVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public ps9(byte b, qhe qheVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = qheVar;
    }
}
