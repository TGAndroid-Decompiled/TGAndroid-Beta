package defpackage;
public final class g9c implements Runnable {
    public final byte a;
    public final h9c b;

    public g9c(h9c h9cVar, byte b) {
        this.a = b;
        this.b = h9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h9c h9cVar = this.b;
        switch (b) {
            case 0:
                h9cVar.F = null;
                if (h9cVar.G != -1) {
                    h9cVar.H.getNotificationCenter().j(h9cVar.G);
                    h9cVar.G = -1;
                    return;
                }
                return;
            default:
                h9cVar.F = null;
                if (h9cVar.G != -1) {
                    h9cVar.H.getNotificationCenter().j(h9cVar.G);
                    h9cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
