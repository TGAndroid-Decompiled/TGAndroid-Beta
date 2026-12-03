package defpackage;
public final class se7 implements Runnable {
    public final byte a;
    public final yg7 b;

    public se7(yg7 yg7Var, byte b) {
        this.a = b;
        this.b = yg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.o3();
                return;
            case 1:
                yg7Var.o3();
                return;
            case 2:
                yg7Var.getMessagesStorage().u1(false);
                ol.d3(new se7(yg7Var, (byte) 10));
                return;
            case 3:
                yg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                yg7Var.X1 = false;
                return;
            case 5:
                yg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                yg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                yg7Var.G(true);
                return;
            case 8:
                yg7Var.X1 = false;
                return;
            case 9:
                yg7Var.L(true);
                return;
            case 10:
                yg7Var.getMessagesController().g5(null);
                yg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                yg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                yg7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                yg7Var.I1.clear();
                yg7Var.J1.b();
                yg7Var.K1.clear();
                yg7Var.L1.clear();
                yg7Var.V0.clear();
                yg7Var.W0.clear();
                yg7Var.X0.clear();
                yg7Var.S0.b();
                yg7Var.T0.b();
                yg7Var.Y0 = 0L;
                yg7Var.Z0 = 0L;
                yg7Var.a1 = 0L;
                yg7Var.l0.clear();
                yg7Var.m0.clear();
                yg7Var.Y1 = false;
                yg7Var.f2 = null;
                yg7Var.g2 = null;
                return;
            case 14:
                ue4.b("cleanup: isUpdating = false");
                yg7Var.getConnectionsManager().setIsUpdating(false);
                yg7Var.N0.b();
                yg7Var.O0.clear();
                yg7Var.Q0.b();
                yg7Var.P0.clear();
                yg7Var.q0.clear();
                yg7Var.r0.b();
                yg7Var.s0.clear();
                yg7Var.t0.b();
                return;
            case 15:
                yg7Var.getNotificationCenter().k(188, new Object[0]);
                yg7Var.getNotificationCenter().k(184, new Object[0]);
                yg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 16:
                yg7Var.t4();
                return;
            case 17:
                yg7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                yg7Var.c2 = false;
                return;
        }
    }
}
