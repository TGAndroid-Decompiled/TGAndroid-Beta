package defpackage;
public final class q4a implements Runnable {
    public final byte a;
    public final u4a b;

    public q4a(u4a u4aVar, byte b) {
        this.a = b;
        this.b = u4aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u4a u4aVar = this.b;
        switch (b) {
            case 0:
                if (u4aVar.W0) {
                    try {
                        if (u4aVar.Z == null) {
                            u4aVar.Z = new oh6();
                        }
                        if (u4aVar.p && u4aVar.Y == null) {
                            u4aVar.Y = new f5a();
                        }
                        if (u4aVar.a0 == null) {
                            u4aVar.a0 = new q6a();
                            return;
                        }
                        return;
                    } catch (RuntimeException e) {
                        u4aVar.z(e);
                        return;
                    }
                }
                return;
            case 1:
                u4aVar.j();
                return;
            case 2:
                u4aVar.L1 = 0L;
                u4aVar.I();
                return;
            case 3:
                u4aVar.j2 = false;
                if (u4aVar.W0) {
                    if (u4aVar.N0 && u4aVar.z0 != 0) {
                        u4aVar.j();
                        return;
                    } else if (u4aVar.d0 != 0) {
                        u4aVar.g();
                        u4aVar.s();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 4:
                u4aVar.I();
                return;
            default:
                if (u4aVar.z0 != 0) {
                    u4aVar.y0 = true;
                    return;
                }
                return;
        }
    }
}
