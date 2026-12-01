package defpackage;
public final class g4c implements Runnable {
    public final byte a;
    public final h4c b;

    public g4c(h4c h4cVar, byte b) {
        this.a = b;
        this.b = h4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h4c h4cVar = this.b;
        switch (b) {
            case 0:
                h4cVar.F = null;
                if (h4cVar.G != -1) {
                    h4cVar.H.getNotificationCenter().j(h4cVar.G);
                    h4cVar.G = -1;
                    return;
                }
                return;
            default:
                h4cVar.F = null;
                if (h4cVar.G != -1) {
                    h4cVar.H.getNotificationCenter().j(h4cVar.G);
                    h4cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
