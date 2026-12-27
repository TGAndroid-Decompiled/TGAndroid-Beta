package defpackage;
public final class u4e implements Runnable {
    public final byte a;
    public final m5e b;

    public u4e(m5e m5eVar, byte b) {
        this.a = b;
        this.b = m5eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m5e m5eVar = this.b;
        switch (b) {
            case 0:
                if (m5eVar.i()) {
                    m5eVar.j();
                    return;
                }
                return;
            default:
                c5e c5eVar = m5eVar.N;
                c5eVar.I1(true);
                a5e a5eVar = m5eVar.y;
                a5eVar.I1(true);
                m5eVar.Q.a(true, true);
                an.a4(a5eVar);
                an.a4(c5eVar);
                return;
        }
    }
}
