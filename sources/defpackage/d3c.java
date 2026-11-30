package defpackage;
public final class d3c implements Runnable {
    public final byte a;
    public final e3c b;

    public d3c(e3c e3cVar, byte b) {
        this.a = b;
        this.b = e3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e3c e3cVar = this.b;
        switch (b) {
            case 0:
                e3cVar.F = null;
                if (e3cVar.G != -1) {
                    e3cVar.H.getNotificationCenter().j(e3cVar.G);
                    e3cVar.G = -1;
                    return;
                }
                return;
            default:
                e3cVar.F = null;
                if (e3cVar.G != -1) {
                    e3cVar.H.getNotificationCenter().j(e3cVar.G);
                    e3cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
