package defpackage;
public final class gcc implements Runnable {
    public final byte a;
    public final hcc b;

    public gcc(hcc hccVar, byte b) {
        this.a = b;
        this.b = hccVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hcc hccVar = this.b;
        switch (b) {
            case 0:
                hccVar.F = null;
                if (hccVar.G != -1) {
                    hccVar.H.getNotificationCenter().j(hccVar.G);
                    hccVar.G = -1;
                    return;
                }
                return;
            default:
                hccVar.F = null;
                if (hccVar.G != -1) {
                    hccVar.H.getNotificationCenter().j(hccVar.G);
                    hccVar.G = -1;
                    return;
                }
                return;
        }
    }
}
