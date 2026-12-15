package defpackage;
public final class r9c implements Runnable {
    public final byte a;
    public final s9c b;

    public r9c(s9c s9cVar, byte b) {
        this.a = b;
        this.b = s9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s9c s9cVar = this.b;
        switch (b) {
            case 0:
                s9cVar.F = null;
                if (s9cVar.G != -1) {
                    s9cVar.H.getNotificationCenter().j(s9cVar.G);
                    s9cVar.G = -1;
                    return;
                }
                return;
            default:
                s9cVar.F = null;
                if (s9cVar.G != -1) {
                    s9cVar.H.getNotificationCenter().j(s9cVar.G);
                    s9cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
