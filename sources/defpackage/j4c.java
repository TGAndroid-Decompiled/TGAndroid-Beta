package defpackage;
public final class j4c implements Runnable {
    public final byte a;
    public final k4c b;

    public j4c(k4c k4cVar, byte b) {
        this.a = b;
        this.b = k4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k4c k4cVar = this.b;
        switch (b) {
            case 0:
                k4cVar.F = null;
                if (k4cVar.G != -1) {
                    k4cVar.H.getNotificationCenter().j(k4cVar.G);
                    k4cVar.G = -1;
                    return;
                }
                return;
            default:
                k4cVar.F = null;
                if (k4cVar.G != -1) {
                    k4cVar.H.getNotificationCenter().j(k4cVar.G);
                    k4cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
