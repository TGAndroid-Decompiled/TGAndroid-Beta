package defpackage;
public final class i5a implements Runnable {
    public final byte a;
    public final m5a b;

    public i5a(m5a m5aVar, byte b) {
        this.a = b;
        this.b = m5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m5a m5aVar = this.b;
        switch (b) {
            case 0:
                if (m5aVar.W0) {
                    try {
                        if (m5aVar.Z == null) {
                            m5aVar.Z = new jh6();
                        }
                        if (m5aVar.p && m5aVar.Y == null) {
                            m5aVar.Y = new x5a();
                        }
                        if (m5aVar.a0 == null) {
                            m5aVar.a0 = new j7a();
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        m5aVar.z(e);
                        return;
                    }
                }
                return;
            case 1:
                m5aVar.j();
                return;
            case 2:
                m5aVar.L1 = 0L;
                m5aVar.I();
                return;
            case 3:
                m5aVar.j2 = false;
                if (m5aVar.W0) {
                    if (m5aVar.N0 && m5aVar.z0 != 0) {
                        m5aVar.j();
                        return;
                    } else if (m5aVar.d0 != 0) {
                        m5aVar.g();
                        m5aVar.s();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                m5aVar.I();
                return;
            default:
                if (m5aVar.z0 != 0) {
                    m5aVar.y0 = true;
                    return;
                }
                return;
        }
    }
}
