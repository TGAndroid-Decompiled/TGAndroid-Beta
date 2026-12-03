package defpackage;
public final class d5c implements Runnable {
    public final byte a;
    public final e5c b;

    public d5c(e5c e5cVar, byte b) {
        this.a = b;
        this.b = e5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e5c e5cVar = this.b;
        switch (b) {
            case 0:
                e5cVar.F = null;
                if (e5cVar.G != -1) {
                    e5cVar.H.getNotificationCenter().j(e5cVar.G);
                    e5cVar.G = -1;
                    return;
                }
                return;
            default:
                e5cVar.F = null;
                if (e5cVar.G != -1) {
                    e5cVar.H.getNotificationCenter().j(e5cVar.G);
                    e5cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
