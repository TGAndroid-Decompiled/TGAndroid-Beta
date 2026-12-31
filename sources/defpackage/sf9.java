package defpackage;
public final class sf9 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final yjf c;

    public sf9(l0b l0bVar, boolean[] zArr, yjf yjfVar) {
        this.a = (byte) 2;
        this.b = zArr;
        this.c = yjfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0] && yjfVar != null) {
                    zArr[0] = true;
                    yjfVar.a(Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                if (!zArr[0] && yjfVar != null) {
                    zArr[0] = true;
                    yjfVar.a(Boolean.TRUE);
                }
                pm.i3(new uj6((byte) 21), 220L);
                return;
            default:
                if (!zArr[0] && yjfVar != null) {
                    yjfVar.a("cancelled");
                    zArr[0] = true;
                    return;
                }
                return;
        }
    }

    public sf9(byte b, yjf yjfVar, boolean[] zArr) {
        this.a = b;
        this.b = zArr;
        this.c = yjfVar;
    }
}
