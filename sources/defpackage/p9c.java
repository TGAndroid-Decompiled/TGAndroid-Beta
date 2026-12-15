package defpackage;
public final class p9c implements Runnable {
    public final byte a;
    public final q9c b;

    public p9c(q9c q9cVar, byte b) {
        this.a = b;
        this.b = q9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q9c q9cVar = this.b;
        switch (b) {
            case 0:
                q9cVar.F = null;
                if (q9cVar.G != -1) {
                    q9cVar.H.getNotificationCenter().j(q9cVar.G);
                    q9cVar.G = -1;
                    return;
                }
                return;
            default:
                q9cVar.F = null;
                if (q9cVar.G != -1) {
                    q9cVar.H.getNotificationCenter().j(q9cVar.G);
                    q9cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
