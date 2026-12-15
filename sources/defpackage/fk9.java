package defpackage;
public final class fk9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final cnc c;

    public fk9(g7b g7bVar, boolean[] zArr, cnc cncVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = cncVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && cncVar != null) {
                    zArr[0] = true;
                    cncVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && cncVar != null) {
                    zArr[0] = true;
                    cncVar.a(Boolean.TRUE);
                }
                bm.g3(new nn6((byte) 19), 220L);
                return;
            default:
                if (!zArr[0] && cncVar != null) {
                    cncVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public fk9(byte b, cnc cncVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = cncVar;
    }
}
