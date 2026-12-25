package defpackage;

import org.telegram.tgnet.TLRPC;
public final class on7 implements Runnable {
    public final byte a;
    public final cq7 b;

    public on7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.u3();
                return;
            case 1:
                cq7Var.getNotificationCenter().k(2, 64);
                return;
            case 2:
                cq7Var.u3();
                return;
            case 3:
                TLRPC.Dialog dialog = cq7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(-j));
                        if (fh2.r0(O0) || O0.restricted) {
                            cq7Var.w4(cq7Var.v2);
                        }
                    } else {
                        cq7Var.w4(dialog);
                    }
                    cq7Var.v2 = null;
                    cq7Var.n5(null);
                    cq7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 4:
                cq7Var.getMessagesStorage().x1(false);
                cn.g3(new on7(cq7Var, (byte) 12));
                return;
            case 5:
                cq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                cq7Var.G(true);
                return;
            case 7:
                cq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 8:
                cq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 9:
                cq7Var.c2 = false;
                return;
            case 10:
                cq7Var.L(true);
                return;
            case 11:
                cq7Var.c2 = false;
                return;
            case 12:
                cq7Var.getMessagesController().n5(null);
                cq7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 13:
                cq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 14:
                cq7Var.getNotificationCenter().k(2, 4);
                return;
            case 15:
                cq7Var.N1.clear();
                cq7Var.O1.b();
                cq7Var.P1.clear();
                cq7Var.Q1.clear();
                cq7Var.a1.clear();
                cq7Var.b1.clear();
                cq7Var.c1.clear();
                cq7Var.X0.b();
                cq7Var.Y0.b();
                cq7Var.d1 = 0L;
                cq7Var.e1 = 0L;
                cq7Var.f1 = 0L;
                cq7Var.q0.clear();
                cq7Var.r0.clear();
                cq7Var.d2 = false;
                cq7Var.k2 = null;
                cq7Var.l2 = null;
                return;
            case 16:
                rk4.b("cleanup: isUpdating = false");
                cq7Var.getConnectionsManager().setIsUpdating(false);
                cq7Var.S0.b();
                cq7Var.T0.clear();
                cq7Var.V0.b();
                cq7Var.U0.clear();
                cq7Var.v0.clear();
                cq7Var.w0.b();
                cq7Var.x0.clear();
                cq7Var.y0.b();
                return;
            case 17:
                cq7Var.getNotificationCenter().k(190, new Object[0]);
                cq7Var.getNotificationCenter().k(186, new Object[0]);
                cq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 18:
                cq7Var.A4();
                return;
            case 19:
                cq7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                cq7Var.D4 = Math.max(0, cq7Var.D4 - 1);
                cq7Var.E4++;
                return;
        }
    }
}
