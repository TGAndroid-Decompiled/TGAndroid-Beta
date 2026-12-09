package defpackage;
public final class t7c implements Runnable {
    public final byte a;
    public final u7c b;

    public t7c(u7c u7cVar, byte b) {
        this.a = b;
        this.b = u7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u7c u7cVar = this.b;
        switch (b) {
            case 0:
                u7cVar.F = null;
                if (u7cVar.G != -1) {
                    u7cVar.H.getNotificationCenter().j(u7cVar.G);
                    u7cVar.G = -1;
                    return;
                }
                return;
            default:
                u7cVar.F = null;
                if (u7cVar.G != -1) {
                    u7cVar.H.getNotificationCenter().j(u7cVar.G);
                    u7cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
