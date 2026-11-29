package defpackage;
public final class v3c implements Runnable {
    public final byte a;
    public final m4c b;

    public v3c(m4c m4cVar, byte b) {
        this.a = b;
        this.b = m4cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m4c m4cVar = this.b;
        switch (b) {
            case 0:
                if (m4cVar.i()) {
                    m4cVar.j();
                    return;
                }
                return;
            default:
                c4c c4cVar = m4cVar.K;
                c4cVar.B1(true);
                a4c a4cVar = m4cVar.y;
                a4cVar.B1(true);
                m4cVar.N.a(true, true);
                hm.V3(a4cVar);
                hm.V3(c4cVar);
                return;
        }
    }
}
