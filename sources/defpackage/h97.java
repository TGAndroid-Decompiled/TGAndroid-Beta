package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h97 implements RequestDelegate {
    public final byte a;
    public final ye7 b;
    public final long c;

    public h97(ye7 ye7Var, long j, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    ye7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ye7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ye7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    hm.c3(new ya7(ye7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    ye7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    ye7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 10:
                ye7Var.getMessagesStorage().r1(j);
                return;
            case 11:
                if (tL_error == null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    ye7 ye7Var2 = this.b;
                    nh7 messagesStorage = ye7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    aq3 aq3Var = messagesStorage.a;
                    long j2 = this.c;
                    aq3Var.c(new mf7(messagesStorage, i, j2, (byte) 7));
                    hm.c3(new as6(ye7Var2, j2, tL_chatOnlines, (byte) 2));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    ye7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.d3(new w97(ye7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    ye7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.d3(new w97(ye7Var, j, (byte) 20), 1000L);
                    return;
                }
                ye7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    ye7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    ye7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (ye7Var.O0(j3) == null) {
                        ye7Var.f3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    ye7Var.f3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                hm.c3(new ya7(ye7Var, j, tLObject));
                return;
        }
    }
}
