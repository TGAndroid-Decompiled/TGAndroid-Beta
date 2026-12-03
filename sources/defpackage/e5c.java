package defpackage;
public final class e5c implements Runnable {
    public final byte a;
    public final f5c b;

    public e5c(f5c f5cVar, byte b) {
        this.a = b;
        this.b = f5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f5c f5cVar = this.b;
        switch (b) {
            case 0:
                f5cVar.F = null;
                if (f5cVar.G != -1) {
                    f5cVar.H.getNotificationCenter().j(f5cVar.G);
                    f5cVar.G = -1;
                    return;
                }
                return;
            default:
                f5cVar.F = null;
                if (f5cVar.G != -1) {
                    f5cVar.H.getNotificationCenter().j(f5cVar.G);
                    f5cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
