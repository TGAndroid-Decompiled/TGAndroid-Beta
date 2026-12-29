package defpackage;
public final class ei7 implements Runnable {
    public final byte a;
    public final mk7 b;

    public ei7(mk7 mk7Var, byte b) {
        this.a = b;
        this.b = mk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                g0c g0cVar = mk7Var.v2;
                if (g0cVar != null) {
                    long j = g0cVar.id;
                    if (j < 0) {
                        bxb O0 = mk7Var.O0(Long.valueOf(-j));
                        if (qe2.r0(O0) || O0.restricted) {
                            mk7Var.v4(mk7Var.v2);
                        }
                    } else {
                        mk7Var.v4(g0cVar);
                    }
                    mk7Var.v2 = null;
                    mk7Var.m5(null);
                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 1:
                mk7Var.s3();
                return;
            case 2:
                mk7Var.getMessagesStorage().z1(false);
                nm.h3(new ei7(mk7Var, (byte) 10));
                return;
            case 3:
                mk7Var.getNotificationCenter().k(2, 8192);
                return;
            case 4:
                mk7Var.getNotificationCenter().k(2, 8192);
                return;
            case 5:
                mk7Var.G(true);
                return;
            case 6:
                mk7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                mk7Var.c2 = false;
                return;
            case 8:
                mk7Var.c2 = false;
                return;
            case 9:
                mk7Var.L(true);
                return;
            case 10:
                mk7Var.getMessagesController().m5(null);
                mk7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 11:
                mk7Var.getNotificationCenter().k(2, 8192);
                return;
            case 12:
                mk7Var.getNotificationCenter().k(2, 4);
                return;
            case 13:
                mk7Var.s3();
                return;
            case 14:
                mk7Var.getNotificationCenter().k(2, 4);
                return;
            case 15:
                mk7Var.N1.clear();
                mk7Var.O1.b();
                mk7Var.P1.clear();
                mk7Var.Q1.clear();
                mk7Var.a1.clear();
                mk7Var.b1.clear();
                mk7Var.c1.clear();
                mk7Var.X0.b();
                mk7Var.Y0.b();
                mk7Var.d1 = 0L;
                mk7Var.e1 = 0L;
                mk7Var.f1 = 0L;
                mk7Var.q0.clear();
                mk7Var.r0.clear();
                mk7Var.d2 = false;
                mk7Var.k2 = null;
                mk7Var.l2 = null;
                return;
            case 16:
                ug4.b("cleanup: isUpdating = false");
                mk7Var.getConnectionsManager().setIsUpdating(false);
                mk7Var.S0.b();
                mk7Var.T0.clear();
                mk7Var.V0.b();
                mk7Var.U0.clear();
                mk7Var.v0.clear();
                mk7Var.w0.b();
                mk7Var.x0.clear();
                mk7Var.y0.b();
                return;
            case 17:
                mk7Var.getNotificationCenter().k(190, new Object[0]);
                mk7Var.getNotificationCenter().k(186, new Object[0]);
                mk7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 18:
                mk7 messagesController = mk7Var.getMessagesController();
                mk7Var.getNotificationCenter().a(messagesController, 141);
                mk7Var.getNotificationCenter().a(messagesController, 142);
                mk7Var.getNotificationCenter().a(messagesController, 143);
                mk7Var.getNotificationCenter().a(messagesController, 145);
                mk7Var.getNotificationCenter().a(messagesController, 146);
                mk7Var.getNotificationCenter().a(messagesController, 21);
                mk7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 19:
                mk7Var.z4();
                return;
            default:
                mk7Var.D4 = Math.max(0, mk7Var.D4 - 1);
                mk7Var.E4++;
                return;
        }
    }
}
