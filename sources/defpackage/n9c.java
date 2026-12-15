package defpackage;
public final class n9c implements Runnable {
    public final byte a;
    public final o9c b;

    public n9c(o9c o9cVar, byte b) {
        this.a = b;
        this.b = o9cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o9c o9cVar = this.b;
        switch (b) {
            case 0:
                o9cVar.F = null;
                if (o9cVar.G != -1) {
                    o9cVar.H.getNotificationCenter().j(o9cVar.G);
                    o9cVar.G = -1;
                    return;
                }
                return;
            default:
                o9cVar.F = null;
                if (o9cVar.G != -1) {
                    o9cVar.H.getNotificationCenter().j(o9cVar.G);
                    o9cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
