package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hk7 implements RequestDelegate {
    public final byte a;
    public final cq7 b;
    public final long c;

    public hk7(cq7 cq7Var, long j, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    cq7Var.Y3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    cq7Var.c4(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    cq7Var.c4(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    cn.g3(new sl7(cq7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    cq7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    cq7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 10:
                cq7Var.getMessagesStorage().u1(j);
                return;
            case 11:
                if (tL_error == null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    cq7 cq7Var2 = this.b;
                    qs7 messagesStorage = cq7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    nv3 nv3Var = messagesStorage.a;
                    long j2 = this.c;
                    nv3Var.b(new tq7(messagesStorage, i, j2, (byte) 7));
                    cn.g3(new dp6(cq7Var2, j2, tL_chatOnlines, (byte) 9));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    cq7Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    cn.h3(new xk7(cq7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    cq7Var.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    cn.h3(new xk7(cq7Var, j, (byte) 19), 1000L);
                    return;
                }
                cq7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    cq7Var.getMessagesStorage().u1(j);
                }
                if (tLObject != null) {
                    cq7Var.e4((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (cq7Var.P0(j3) == null) {
                        cq7Var.j3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    cq7Var.j3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                cn.g3(new sl7(cq7Var, j, tLObject));
                return;
        }
    }
}
