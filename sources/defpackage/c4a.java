package defpackage;
public final class c4a implements Runnable {
    public final byte a;
    public final g4a b;

    public c4a(g4a g4aVar, byte b) {
        this.a = b;
        this.b = g4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g4a g4aVar = this.b;
        switch (b) {
            case 0:
                if (g4aVar.W0) {
                    try {
                        if (g4aVar.Z == null) {
                            g4aVar.Z = new hg6();
                        }
                        if (g4aVar.p && g4aVar.Y == null) {
                            g4aVar.Y = new r4a();
                        }
                        if (g4aVar.a0 == null) {
                            g4aVar.a0 = new c6a();
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        g4aVar.w(e);
                        return;
                    }
                }
                return;
            case 1:
                g4aVar.h();
                return;
            case 2:
                g4aVar.K1 = 0L;
                g4aVar.E();
                return;
            case 3:
                g4aVar.d2 = false;
                if (g4aVar.W0) {
                    if (g4aVar.N0 && g4aVar.z0 != 0) {
                        g4aVar.h();
                        return;
                    } else if (g4aVar.d0 != 0) {
                        g4aVar.f();
                        g4aVar.p();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                g4aVar.E();
                return;
            default:
                if (g4aVar.z0 != 0) {
                    g4aVar.y0 = true;
                    return;
                }
                return;
        }
    }
}
