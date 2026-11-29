package defpackage;
public final class tc7 implements Runnable {
    public final byte a;
    public final ye7 b;

    public tc7(ye7 ye7Var, byte b) {
        this.a = b;
        this.b = ye7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.q3();
                return;
            case 1:
                ye7Var.q3();
                return;
            case 2:
                ye7Var.getMessagesStorage().u1(false);
                hm.c3(new tc7(ye7Var, (byte) 10));
                return;
            case 3:
                ye7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                ye7Var.X1 = false;
                return;
            case 5:
                ye7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                ye7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                ye7Var.G(true);
                return;
            case 8:
                ye7Var.X1 = false;
                return;
            case 9:
                ye7Var.L(true);
                return;
            case 10:
                ye7Var.getMessagesController().i5(null);
                ye7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                ye7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                ye7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                ye7Var.I1.clear();
                ye7Var.J1.b();
                ye7Var.K1.clear();
                ye7Var.L1.clear();
                ye7Var.V0.clear();
                ye7Var.W0.clear();
                ye7Var.X0.clear();
                ye7Var.S0.b();
                ye7Var.T0.b();
                ye7Var.Y0 = 0L;
                ye7Var.Z0 = 0L;
                ye7Var.a1 = 0L;
                ye7Var.l0.clear();
                ye7Var.m0.clear();
                ye7Var.Y1 = false;
                ye7Var.f2 = null;
                ye7Var.g2 = null;
                return;
            case 14:
                fd4.b("cleanup: isUpdating = false");
                ye7Var.getConnectionsManager().setIsUpdating(false);
                ye7Var.N0.b();
                ye7Var.O0.clear();
                ye7Var.Q0.b();
                ye7Var.P0.clear();
                ye7Var.q0.clear();
                ye7Var.r0.b();
                ye7Var.s0.clear();
                ye7Var.t0.b();
                return;
            case 15:
                ye7Var.getNotificationCenter().k(188, new Object[0]);
                ye7Var.getNotificationCenter().k(184, new Object[0]);
                ye7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 16:
                ye7Var.v4();
                return;
            case 17:
                ye7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                ye7Var.c2 = false;
                return;
        }
    }
}
