package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hb7 implements RequestDelegate {
    public final byte a;
    public final zg7 b;
    public final long c;

    public hb7(zg7 zg7Var, long j, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    zg7Var.R3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    zg7Var.V3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    zg7Var.V3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    ol.d3(new yc7(zg7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    zg7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    zg7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 10:
                zg7Var.getMessagesStorage().r1(j);
                return;
            case 11:
                if (tL_error == null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    zg7 zg7Var2 = this.b;
                    pj7 messagesStorage = zg7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    uq3 uq3Var = messagesStorage.a;
                    long j2 = this.c;
                    uq3Var.c(new mh7(messagesStorage, i, j2, (byte) 7));
                    ol.d3(new zt6(zg7Var2, j2, tL_chatOnlines, (byte) 2));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    zg7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.e3(new wb7(zg7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    zg7Var.getMessagesController().X3((TLRPC.Updates) tLObject, false);
                    ol.e3(new wb7(zg7Var, j, (byte) 20), 1000L);
                    return;
                }
                zg7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    zg7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (zg7Var.N0(j3) == null) {
                        zg7Var.d3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    zg7Var.d3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                ol.d3(new yc7(zg7Var, j, tLObject));
                return;
        }
    }
}
