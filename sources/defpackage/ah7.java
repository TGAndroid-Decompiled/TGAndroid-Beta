package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ah7 implements Runnable {
    public final byte a;
    public final oj7 b;

    public ah7(oj7 oj7Var, byte b) {
        this.a = b;
        this.b = oj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                oj7Var.getNotificationCenter().k(2, 64);
                return;
            case 1:
                TLRPC.Dialog dialog = oj7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = oj7Var.M0(Long.valueOf(-j));
                        if (bf2.r0(M0) || M0.restricted) {
                            oj7Var.r4(oj7Var.s2);
                        }
                    } else {
                        oj7Var.r4(dialog);
                    }
                    oj7Var.s2 = null;
                    oj7Var.i5(null);
                    oj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 2:
                oj7Var.p3();
                return;
            case 3:
                oj7Var.getMessagesStorage().x1(false);
                bm.f3(new ah7(oj7Var, (byte) 11));
                return;
            case 4:
                oj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 5:
                oj7Var.G(true);
                return;
            case 6:
                oj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                oj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 8:
                oj7Var.Z1 = false;
                return;
            case 9:
                oj7Var.L(true);
                return;
            case 10:
                oj7Var.Z1 = false;
                return;
            case 11:
                oj7Var.getMessagesController().i5(null);
                oj7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 12:
                oj7Var.getNotificationCenter().k(2, 8192);
                return;
            case 13:
                oj7Var.getNotificationCenter().k(2, 4);
                return;
            case 14:
                oj7Var.K1.clear();
                oj7Var.L1.b();
                oj7Var.M1.clear();
                oj7Var.N1.clear();
                oj7Var.X0.clear();
                oj7Var.Y0.clear();
                oj7Var.Z0.clear();
                oj7Var.U0.b();
                oj7Var.V0.b();
                oj7Var.a1 = 0L;
                oj7Var.b1 = 0L;
                oj7Var.c1 = 0L;
                oj7Var.n0.clear();
                oj7Var.o0.clear();
                oj7Var.a2 = false;
                oj7Var.h2 = null;
                oj7Var.i2 = null;
                return;
            case 15:
                cg4.b("cleanup: isUpdating = false");
                oj7Var.getConnectionsManager().setIsUpdating(false);
                oj7Var.P0.b();
                oj7Var.Q0.clear();
                oj7Var.S0.b();
                oj7Var.R0.clear();
                oj7Var.s0.clear();
                oj7Var.t0.b();
                oj7Var.u0.clear();
                oj7Var.v0.b();
                return;
            case 16:
                oj7Var.getNotificationCenter().k(190, new Object[0]);
                oj7Var.getNotificationCenter().k(186, new Object[0]);
                oj7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 17:
                oj7Var.v4();
                return;
            case 18:
                oj7Var.getNotificationCenter().k(2, 4);
                return;
            case 19:
                oj7Var.e2 = false;
                return;
            default:
                oj7Var.z4 = Math.max(0, oj7Var.z4 - 1);
                oj7Var.A4++;
                return;
        }
    }
}
