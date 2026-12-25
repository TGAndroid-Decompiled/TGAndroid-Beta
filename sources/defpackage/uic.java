package defpackage;
public final class uic implements Runnable {
    public final byte a;
    public final vic b;

    public uic(vic vicVar, byte b) {
        this.a = b;
        this.b = vicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vic vicVar = this.b;
        switch (b) {
            case 0:
                vicVar.F = null;
                if (vicVar.G != -1) {
                    vicVar.H.getNotificationCenter().j(vicVar.G);
                    vicVar.G = -1;
                    return;
                }
                return;
            default:
                vicVar.F = null;
                if (vicVar.G != -1) {
                    vicVar.H.getNotificationCenter().j(vicVar.G);
                    vicVar.G = -1;
                    return;
                }
                return;
        }
    }
}
