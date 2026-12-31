package defpackage;
public final class je7 implements Runnable {
    public final byte a;
    public final gg7 b;

    public je7(gg7 gg7Var, byte b) {
        this.a = b;
        this.b = gg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                gg7Var.c2 = false;
                return;
            case 1:
                gg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 2:
                gg7Var.G(true);
                return;
            case 3:
                gg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                gg7Var.c2 = false;
                return;
            case 5:
                gg7Var.L(true);
                return;
            case 6:
                gg7Var.getMessagesController().m5(null);
                gg7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 7:
                gg7Var.getNotificationCenter().k(2, 8192);
                return;
            case 8:
                gg7Var.getNotificationCenter().k(2, 4);
                return;
            case 9:
                gg7Var.s3();
                return;
            case 10:
                gg7Var.getNotificationCenter().k(2, 4);
                return;
            case 11:
                gg7Var.N1.clear();
                gg7Var.O1.b();
                gg7Var.P1.clear();
                gg7Var.Q1.clear();
                gg7Var.a1.clear();
                gg7Var.b1.clear();
                gg7Var.c1.clear();
                gg7Var.X0.b();
                gg7Var.Y0.b();
                gg7Var.d1 = 0L;
                gg7Var.e1 = 0L;
                gg7Var.f1 = 0L;
                gg7Var.q0.clear();
                gg7Var.r0.clear();
                gg7Var.d2 = false;
                gg7Var.k2 = null;
                gg7Var.l2 = null;
                return;
            case 12:
                qe4.b("cleanup: isUpdating = false");
                gg7Var.getConnectionsManager().setIsUpdating(false);
                gg7Var.S0.b();
                gg7Var.T0.clear();
                gg7Var.V0.b();
                gg7Var.U0.clear();
                gg7Var.v0.clear();
                gg7Var.w0.b();
                gg7Var.x0.clear();
                gg7Var.y0.b();
                return;
            case 13:
                gg7Var.getNotificationCenter().k(190, new Object[0]);
                gg7Var.getNotificationCenter().k(186, new Object[0]);
                gg7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 14:
                gg7 messagesController = gg7Var.getMessagesController();
                gg7Var.getNotificationCenter().a(messagesController, 141);
                gg7Var.getNotificationCenter().a(messagesController, 142);
                gg7Var.getNotificationCenter().a(messagesController, 143);
                gg7Var.getNotificationCenter().a(messagesController, 145);
                gg7Var.getNotificationCenter().a(messagesController, 146);
                gg7Var.getNotificationCenter().a(messagesController, 21);
                gg7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 15:
                gg7Var.z4();
                return;
            case 16:
                p71 p71Var = gg7Var.C4;
                if (p71Var != null) {
                    p71Var.a(Boolean.TRUE);
                    gg7Var.C4 = null;
                    return;
                }
                return;
            case 17:
                gg7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 18:
                p71 p71Var2 = gg7Var.C4;
                if (p71Var2 != null) {
                    p71Var2.a(Boolean.TRUE);
                    gg7Var.C4 = null;
                    return;
                }
                return;
            case 19:
                p71 p71Var3 = gg7Var.C4;
                if (p71Var3 != null) {
                    p71Var3.a(Boolean.FALSE);
                    gg7Var.C4 = null;
                    return;
                }
                return;
            default:
                gg7Var.D4 = Math.max(0, gg7Var.D4 - 1);
                gg7Var.E4++;
                return;
        }
    }
}
