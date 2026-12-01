package defpackage;
public final class ae7 implements Runnable {
    public final byte a;
    public final fg7 b;

    public ae7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.p3();
                return;
            case 1:
                fg7Var.p3();
                return;
            case 2:
                fg7Var.getMessagesStorage().u1(false);
                gl.d3(new ae7(fg7Var, (byte) 10));
                return;
            case 3:
                fg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                fg7Var.X1 = false;
                return;
            case 5:
                fg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                fg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                fg7Var.G(true);
                return;
            case 8:
                fg7Var.X1 = false;
                return;
            case 9:
                fg7Var.L(true);
                return;
            case 10:
                fg7Var.getMessagesController().h5(null);
                fg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                fg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                fg7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                fg7Var.I1.clear();
                fg7Var.J1.b();
                fg7Var.K1.clear();
                fg7Var.L1.clear();
                fg7Var.V0.clear();
                fg7Var.W0.clear();
                fg7Var.X0.clear();
                fg7Var.S0.b();
                fg7Var.T0.b();
                fg7Var.Y0 = 0L;
                fg7Var.Z0 = 0L;
                fg7Var.a1 = 0L;
                fg7Var.l0.clear();
                fg7Var.m0.clear();
                fg7Var.Y1 = false;
                fg7Var.f2 = null;
                fg7Var.g2 = null;
                return;
            case 14:
                ae4.b("cleanup: isUpdating = false");
                fg7Var.getConnectionsManager().setIsUpdating(false);
                fg7Var.N0.b();
                fg7Var.O0.clear();
                fg7Var.Q0.b();
                fg7Var.P0.clear();
                fg7Var.q0.clear();
                fg7Var.r0.b();
                fg7Var.s0.clear();
                fg7Var.t0.b();
                return;
            case 15:
                fg7Var.getNotificationCenter().k(188, new Object[0]);
                fg7Var.getNotificationCenter().k(184, new Object[0]);
                fg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 16:
                fg7Var.u4();
                return;
            case 17:
                fg7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                fg7Var.c2 = false;
                return;
        }
    }
}
