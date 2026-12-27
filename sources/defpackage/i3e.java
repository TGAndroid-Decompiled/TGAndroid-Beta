package defpackage;
public final class i3e implements Runnable {
    public final byte a;
    public final j3e b;

    public i3e(j3e j3eVar, byte b) {
        this.a = b;
        this.b = j3eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j3e j3eVar = this.b;
        switch (b) {
            case 0:
                j3eVar.F = null;
                if (j3eVar.G != -1) {
                    j3eVar.H.getNotificationCenter().j(j3eVar.G);
                    j3eVar.G = -1;
                    return;
                }
                return;
            default:
                j3eVar.F = null;
                if (j3eVar.G != -1) {
                    j3eVar.H.getNotificationCenter().j(j3eVar.G);
                    j3eVar.G = -1;
                    return;
                }
                return;
        }
    }
}
