package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class el7 implements RequestDelegate {
    public final byte a;
    public final kq7 b;
    public final long c;

    public el7(kq7 kq7Var, long j, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    ukc ukcVar = (ukc) tLObject;
                    kq7Var.d4(ukcVar.pts, -1, ukcVar.pts_count);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 3:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 4:
                if (tL_error == null) {
                    ukc ukcVar2 = (ukc) tLObject;
                    kq7Var.d4(ukcVar2.pts, -1, ukcVar2.pts_count);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    an.h3(new bm7(kq7Var, tLObject, j));
                    return;
                }
                return;
            case 6:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                } else {
                    kq7Var.getClass();
                    return;
                }
            case 7:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                } else {
                    kq7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 9:
                kq7Var.getMessagesStorage().v1(j);
                return;
            case 10:
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                    return;
                }
                return;
            case 11:
                if (tLObject != null) {
                    d2c d2cVar = (d2c) tLObject;
                    kq7 kq7Var2 = this.b;
                    at7 messagesStorage = kq7Var2.getMessagesStorage();
                    int i = d2cVar.onlines;
                    jv3 jv3Var = messagesStorage.a;
                    long j2 = this.c;
                    jv3Var.b(new cr7(messagesStorage, i, j2, (byte) 7));
                    an.h3(new zo6(kq7Var2, j2, d2cVar, (byte) 9));
                    return;
                }
                return;
            case 12:
                if (tL_error == null) {
                    kq7Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.i3(new bl7(kq7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    kq7Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.i3(new bl7(kq7Var, j, (byte) 19), 1000L);
                    return;
                }
                kq7Var.getClass();
                return;
            case 14:
                if (j != 0) {
                    kq7Var.getMessagesStorage().v1(j);
                }
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 15:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (kq7Var.P0(j3) == null) {
                        kq7Var.j3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    kq7Var.j3(0, -j, true);
                    return;
                } else {
                    return;
                }
            case 16:
                an.h3(new bm7(kq7Var, j, tLObject));
                return;
            default:
                if (tLObject instanceof pic) {
                    kq7Var.Z3(j, (pic) tLObject);
                    return;
                }
                return;
        }
    }
}
