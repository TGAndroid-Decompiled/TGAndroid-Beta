package defpackage;
public final class l4c implements Runnable {
    public final byte a;
    public final m4c b;

    public l4c(m4c m4cVar, byte b) {
        this.a = b;
        this.b = m4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m4c m4cVar = this.b;
        switch (b) {
            case 0:
                m4cVar.F = null;
                if (m4cVar.G != -1) {
                    m4cVar.H.getNotificationCenter().j(m4cVar.G);
                    m4cVar.G = -1;
                    return;
                }
                return;
            default:
                m4cVar.F = null;
                if (m4cVar.G != -1) {
                    m4cVar.H.getNotificationCenter().j(m4cVar.G);
                    m4cVar.G = -1;
                    return;
                }
                return;
        }
    }
}
