package defpackage;
public final class n7c implements Runnable {
    public final byte a;
    public final o7c b;

    public n7c(o7c o7cVar, byte b) {
        this.a = b;
        this.b = o7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o7c o7cVar = this.b;
        switch (b) {
            case 0:
                o7cVar.F = null;
                if (o7cVar.G != -1) {
                    o7cVar.H.getNotificationCenter().j(o7cVar.G);
                    o7cVar.G = -1;
                    return;
                }
                return;
            default:
                o7cVar.F = null;
                if (o7cVar.G != -1) {
                    o7cVar.H.getNotificationCenter().j(o7cVar.G);
                    o7cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
