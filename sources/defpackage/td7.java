package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class td7 implements RequestDelegate {
    public final byte a;
    public final lj7 b;
    public final long c;

    public td7(lj7 lj7Var, long j, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    lj7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    lj7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    lj7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    bm.f3(new bf7(lj7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    lj7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    lj7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 10:
                lj7Var.getMessagesStorage().u1(j);
                return;
            case 11:
                if (tL_error == null) {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    lj7 lj7Var2 = this.b;
                    zl7 messagesStorage = lj7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    sr3 sr3Var = messagesStorage.a;
                    long j2 = this.c;
                    sr3Var.b(new ck7(messagesStorage, i, j2, (byte) 7));
                    bm.f3(new hw6(lj7Var2, j2, tL_chatOnlines, (byte) 7));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    lj7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new ie7(lj7Var, j, (byte) 19), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    lj7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.g3(new ie7(lj7Var, j, (byte) 21), 1000L);
                    return;
                }
                lj7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    lj7Var.getMessagesStorage().u1(j);
                }
                if (tLObject != null) {
                    lj7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (lj7Var.N0(j3) == null) {
                        lj7Var.e3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    lj7Var.e3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                bm.f3(new bf7(lj7Var, j, tLObject));
                return;
        }
    }
}
