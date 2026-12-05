package defpackage;
public final class s6c implements Runnable {
    public final byte a;
    public final t6c b;

    public s6c(t6c t6cVar, byte b) {
        this.a = b;
        this.b = t6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t6c t6cVar = this.b;
        switch (b) {
            case 0:
                t6cVar.F = null;
                if (t6cVar.G != -1) {
                    t6cVar.H.getNotificationCenter().j(t6cVar.G);
                    t6cVar.G = -1;
                    return;
                }
                return;
            default:
                t6cVar.F = null;
                if (t6cVar.G != -1) {
                    t6cVar.H.getNotificationCenter().j(t6cVar.G);
                    t6cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
