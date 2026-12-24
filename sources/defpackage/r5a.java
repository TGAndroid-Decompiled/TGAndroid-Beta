package defpackage;
public final class r5a implements Runnable {
    public final byte a;
    public final v5a b;

    public r5a(v5a v5aVar, byte b) {
        this.a = b;
        this.b = v5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v5a v5aVar = this.b;
        switch (b) {
            case 0:
                if (v5aVar.W0) {
                    try {
                        if (v5aVar.Z == null) {
                            v5aVar.Z = new qh6();
                        }
                        if (v5aVar.p && v5aVar.Y == null) {
                            v5aVar.Y = new g6a();
                        }
                        if (v5aVar.a0 == null) {
                            v5aVar.a0 = new q7a();
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        v5aVar.x(e);
                        return;
                    }
                }
                return;
            case 1:
                v5aVar.i();
                return;
            case 2:
                v5aVar.L1 = 0L;
                v5aVar.F();
                return;
            case 3:
                v5aVar.e2 = false;
                if (v5aVar.W0) {
                    if (v5aVar.N0 && v5aVar.z0 != 0) {
                        v5aVar.i();
                        return;
                    } else if (v5aVar.d0 != 0) {
                        v5aVar.g();
                        v5aVar.q();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                v5aVar.F();
                return;
            default:
                if (v5aVar.z0 != 0) {
                    v5aVar.y0 = true;
                    return;
                }
                return;
        }
    }
}
