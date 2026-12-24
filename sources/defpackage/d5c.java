package defpackage;
public final class d5c implements Runnable {
    public final byte a;
    public final m5c b;

    public d5c(m5c m5cVar, byte b) {
        this.a = b;
        this.b = m5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m5c m5cVar = this.b;
        switch (b) {
            case 0:
                m5cVar.x();
                return;
            case 1:
                k5c k5cVar = m5cVar.N;
                if (k5cVar != null) {
                    long j = k5cVar.a;
                    if (j > 0) {
                        m5cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                f5c f5cVar = m5cVar.a;
                if (f5cVar != null) {
                    f5cVar.c0();
                    return;
                }
                return;
            default:
                f5c f5cVar2 = m5cVar.a;
                if (f5cVar2 != null) {
                    f5cVar2.t();
                    return;
                }
                return;
        }
    }
}
