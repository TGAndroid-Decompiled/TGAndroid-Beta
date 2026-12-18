package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mj7 implements RequestDelegate {
    public final byte a;
    public final ep7 b;
    public final long c;

    public mj7(ep7 ep7Var, long j, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    ep7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ep7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ep7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    cm.f3(new tk7(ep7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    ep7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                } else {
                    ep7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 10:
                ep7Var.getMessagesStorage().u1(j);
                return;
            case 11:
                if (tL_error == null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    ep7 ep7Var2 = this.b;
                    sr7 messagesStorage = ep7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    iu3 iu3Var = messagesStorage.a;
                    long j2 = this.c;
                    iu3Var.b(new vp7(messagesStorage, i, j2, (byte) 7));
                    cm.f3(new xn6(ep7Var2, j2, tL_chatOnlines, (byte) 9));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    ep7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cm.g3(new bk7(ep7Var, j, (byte) 19), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    ep7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cm.g3(new bk7(ep7Var, j, (byte) 21), 1000L);
                    return;
                }
                ep7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    ep7Var.getMessagesStorage().u1(j);
                }
                if (tLObject != null) {
                    ep7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (ep7Var.N0(j3) == null) {
                        ep7Var.e3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    ep7Var.e3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                cm.f3(new tk7(ep7Var, j, tLObject));
                return;
        }
    }
}
