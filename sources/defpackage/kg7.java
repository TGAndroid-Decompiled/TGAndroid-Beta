package defpackage;

import org.telegram.tgnet.TLRPC;
public final class kg7 implements Runnable {
    public final byte a;
    public final xi7 b;

    public kg7(xi7 xi7Var, byte b) {
        this.a = b;
        this.b = xi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.getNotificationCenter().k(2, 64);
                return;
            case 1:
                TLRPC.Dialog dialog = xi7Var.s2;
                if (dialog != null) {
                    long j = dialog.id;
                    if (j < 0) {
                        TLRPC.Chat M0 = xi7Var.M0(Long.valueOf(-j));
                        if (we2.r0(M0) || M0.restricted) {
                            xi7Var.r4(xi7Var.s2);
                        }
                    } else {
                        xi7Var.r4(dialog);
                    }
                    xi7Var.s2 = null;
                    xi7Var.i5(null);
                    xi7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 2:
                xi7Var.p3();
                return;
            case 3:
                xi7Var.getMessagesStorage().v1(false);
                bm.f3(new kg7(xi7Var, (byte) 11));
                return;
            case 4:
                xi7Var.getNotificationCenter().k(2, 8192);
                return;
            case 5:
                xi7Var.G(true);
                return;
            case 6:
                xi7Var.getNotificationCenter().k(2, 8192);
                return;
            case 7:
                xi7Var.getNotificationCenter().k(2, 8192);
                return;
            case 8:
                xi7Var.Z1 = false;
                return;
            case 9:
                xi7Var.L(true);
                return;
            case 10:
                xi7Var.Z1 = false;
                return;
            case 11:
                xi7Var.getMessagesController().i5(null);
                xi7Var.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 12:
                xi7Var.getNotificationCenter().k(2, 8192);
                return;
            case 13:
                xi7Var.getNotificationCenter().k(2, 4);
                return;
            case 14:
                xi7Var.K1.clear();
                xi7Var.L1.b();
                xi7Var.M1.clear();
                xi7Var.N1.clear();
                xi7Var.X0.clear();
                xi7Var.Y0.clear();
                xi7Var.Z0.clear();
                xi7Var.U0.b();
                xi7Var.V0.b();
                xi7Var.a1 = 0L;
                xi7Var.b1 = 0L;
                xi7Var.c1 = 0L;
                xi7Var.n0.clear();
                xi7Var.o0.clear();
                xi7Var.a2 = false;
                xi7Var.h2 = null;
                xi7Var.i2 = null;
                return;
            case 15:
                mf4.b("cleanup: isUpdating = false");
                xi7Var.getConnectionsManager().setIsUpdating(false);
                xi7Var.P0.b();
                xi7Var.Q0.clear();
                xi7Var.S0.b();
                xi7Var.R0.clear();
                xi7Var.s0.clear();
                xi7Var.t0.b();
                xi7Var.u0.clear();
                xi7Var.v0.b();
                return;
            case 16:
                xi7Var.getNotificationCenter().k(190, new Object[0]);
                xi7Var.getNotificationCenter().k(186, new Object[0]);
                xi7Var.getNotificationCenter().k(3, new Object[0]);
                return;
            case 17:
                xi7Var.v4();
                return;
            case 18:
                xi7Var.getNotificationCenter().k(2, 4);
                return;
            case 19:
                xi7Var.e2 = false;
                return;
            default:
                xi7Var.z4 = Math.max(0, xi7Var.z4 - 1);
                xi7Var.A4++;
                return;
        }
    }
}
