package defpackage;
public final class te7 implements Runnable {
    public final byte a;
    public final zg7 b;

    public te7(zg7 zg7Var, byte b) {
        this.a = b;
        this.b = zg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.o3();
                return;
            case 1:
                zg7Var.o3();
                return;
            case 2:
                zg7Var.getMessagesStorage().u1(false);
                ol.d3(new te7(zg7Var, (byte) 10));
                return;
            case 3:
                zg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                zg7Var.X1 = false;
                return;
            case 5:
                zg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                zg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                zg7Var.G(true);
                return;
            case 8:
                zg7Var.X1 = false;
                return;
            case 9:
                zg7Var.L(true);
                return;
            case 10:
                zg7Var.getMessagesController().g5(null);
                zg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                zg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                zg7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                zg7Var.I1.clear();
                zg7Var.J1.b();
                zg7Var.K1.clear();
                zg7Var.L1.clear();
                zg7Var.V0.clear();
                zg7Var.W0.clear();
                zg7Var.X0.clear();
                zg7Var.S0.b();
                zg7Var.T0.b();
                zg7Var.Y0 = 0L;
                zg7Var.Z0 = 0L;
                zg7Var.a1 = 0L;
                zg7Var.l0.clear();
                zg7Var.m0.clear();
                zg7Var.Y1 = false;
                zg7Var.f2 = null;
                zg7Var.g2 = null;
                return;
            case 14:
                ve4.b("cleanup: isUpdating = false");
                zg7Var.getConnectionsManager().setIsUpdating(false);
                zg7Var.N0.b();
                zg7Var.O0.clear();
                zg7Var.Q0.b();
                zg7Var.P0.clear();
                zg7Var.q0.clear();
                zg7Var.r0.b();
                zg7Var.s0.clear();
                zg7Var.t0.b();
                return;
            case 15:
                zg7Var.getNotificationCenter().k(188, new Object[0]);
                zg7Var.getNotificationCenter().k(184, new Object[0]);
                zg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 16:
                zg7Var.t4();
                return;
            case 17:
                zg7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                zg7Var.c2 = false;
                return;
        }
    }
}
