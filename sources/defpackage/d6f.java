package defpackage;
public final class d6f implements Runnable {
    public final byte a;
    public final e6f b;

    public d6f(e6f e6fVar, byte b) {
        this.a = b;
        this.b = e6fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e6f e6fVar = this.b;
        switch (b) {
            case 0:
                e6fVar.F = null;
                if (e6fVar.G != -1) {
                    e6fVar.H.getNotificationCenter().j(e6fVar.G);
                    e6fVar.G = -1;
                    return;
                }
                return;
            default:
                e6fVar.F = null;
                if (e6fVar.G != -1) {
                    e6fVar.H.getNotificationCenter().j(e6fVar.G);
                    e6fVar.G = -1;
                    return;
                }
                return;
        }
    }
}
