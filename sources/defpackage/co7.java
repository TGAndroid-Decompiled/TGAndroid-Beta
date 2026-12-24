package defpackage;

import org.telegram.tgnet.TLRPC;
public final class co7 implements Runnable {
    public final byte a;
    public final pq7 b;

    public co7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                pq7Var.t3();
                return;
            case 1:
                pq7Var.getNotificationCenter().k(2, 64);
                return;
            case 2:
                pq7Var.t3();
                return;
            case 3:
                TLRPC.Dialog dialog = pq7Var.v2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(-j));
                        if (hh2.r0(N0) || N0.restricted) {
                            pq7Var.v4(pq7Var.v2);
                        }
                    } else {
                        pq7Var.v4(dialog);
                    }
                    pq7Var.v2 = null;
                    pq7Var.m5(null);
                    pq7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 4:
                pq7Var.getMessagesStorage().x1(false);
                cn.g3(new co7(pq7Var, (byte) 12));
                return;
            case 5:
                pq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 6:
                pq7Var.G(true);
                return;
            case 7:
                pq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 8:
                pq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 9:
                pq7Var.c2 = false;
                return;
            case 10:
                pq7Var.L(true);
                return;
            case 11:
                pq7Var.c2 = false;
                return;
            case 12:
                pq7Var.getMessagesController().m5(null);
                pq7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 13:
                pq7Var.getNotificationCenter().k(2, 8192);
                return;
            case 14:
                pq7Var.getNotificationCenter().k(2, 4);
                return;
            case 15:
                pq7Var.N1.clear();
                pq7Var.O1.b();
                pq7Var.P1.clear();
                pq7Var.Q1.clear();
                pq7Var.a1.clear();
                pq7Var.b1.clear();
                pq7Var.c1.clear();
                pq7Var.X0.b();
                pq7Var.Y0.b();
                pq7Var.d1 = 0L;
                pq7Var.e1 = 0L;
                pq7Var.f1 = 0L;
                pq7Var.q0.clear();
                pq7Var.r0.clear();
                pq7Var.d2 = false;
                pq7Var.k2 = null;
                pq7Var.l2 = null;
                return;
            case 16:
                tk4.b("cleanup: isUpdating = false");
                pq7Var.getConnectionsManager().setIsUpdating(false);
                pq7Var.S0.b();
                pq7Var.T0.clear();
                pq7Var.V0.b();
                pq7Var.U0.clear();
                pq7Var.v0.clear();
                pq7Var.w0.b();
                pq7Var.x0.clear();
                pq7Var.y0.b();
                return;
            case 17:
                pq7Var.getNotificationCenter().k(190, new Object[0]);
                pq7Var.getNotificationCenter().k(186, new Object[0]);
                pq7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 18:
                pq7Var.z4();
                return;
            case 19:
                pq7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                pq7Var.D4 = Math.max(0, pq7Var.D4 - 1);
                pq7Var.E4++;
                return;
        }
    }
}
