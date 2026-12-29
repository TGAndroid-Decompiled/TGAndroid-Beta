package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pe7 implements RequestDelegate {
    public final byte a;
    public final mk7 b;
    public final long c;

    public pe7(mk7 mk7Var, long j, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof g9d) {
                    mk7Var.X3(j, (g9d) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    rcd rcdVar = (rcd) tLObject;
                    mk7Var.b4(rcdVar.pts, -1, rcdVar.pts_count);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 4:
                if (tL_error == null) {
                    nm.h3(new hg7(mk7Var, tLObject, j));
                    return;
                }
                return;
            case 5:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    rcd rcdVar2 = (rcd) tLObject;
                    mk7Var.b4(rcdVar2.pts, -1, rcdVar2.pts_count);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                } else {
                    mk7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                } else {
                    mk7Var.getClass();
                    return;
                }
            case 9:
                mk7Var.getMessagesStorage().w1(j);
                return;
            case 10:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 11:
                if (tL_error == null) {
                    mk7Var.d4((y1d) tLObject, false);
                }
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    syb sybVar = (syb) tLObject;
                    mk7 mk7Var2 = this.b;
                    cn7 messagesStorage = mk7Var2.getMessagesStorage();
                    int i = sybVar.onlines;
                    js3 js3Var = messagesStorage.a;
                    long j2 = this.c;
                    js3Var.b(new cl7(messagesStorage, i, j2, (byte) 7));
                    nm.h3(new oj6(mk7Var2, j2, sybVar, (byte) 9));
                    return;
                }
                return;
            case 13:
                if (j != 0) {
                    mk7Var.getMessagesStorage().w1(j);
                }
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    mk7Var.getMessagesController().d4((y1d) tLObject, false);
                    nm.i3(new ki7(mk7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 15:
                if (tL_error == null) {
                    mk7Var.getMessagesController().d4((y1d) tLObject, false);
                    nm.i3(new ki7(mk7Var, j, (byte) 19), 1000L);
                    return;
                }
                mk7Var.getClass();
                return;
            case 16:
                if (mob.d(psb.boolTrue, tLObject)) {
                    long j3 = -j;
                    if (mk7Var.P0(j3) == null) {
                        mk7Var.h3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    mk7Var.h3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                nm.h3(new hg7(mk7Var, j, tLObject));
                return;
        }
    }
}
