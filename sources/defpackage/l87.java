package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class l87 implements RequestDelegate {
    public final byte a;
    public final ce7 b;
    public final long c;

    public l87(ce7 ce7Var, long j, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    ce7Var.S3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ce7Var.W3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    ce7Var.W3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    gl.d3(new ca7(ce7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    ce7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    ce7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 10:
                ce7Var.getMessagesStorage().r1(j);
                return;
            case 11:
                if (tL_error == null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    ce7 ce7Var2 = this.b;
                    rg7 messagesStorage = ce7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    dp3 dp3Var = messagesStorage.a;
                    long j2 = this.c;
                    dp3Var.c(new qe7(messagesStorage, i, j2, (byte) 7));
                    gl.d3(new fr6(ce7Var2, j2, tL_chatOnlines, (byte) 2));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    ce7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new a97(ce7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    ce7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new a97(ce7Var, j, (byte) 20), 1000L);
                    return;
                }
                ce7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    ce7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    ce7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (ce7Var.N0(j3) == null) {
                        ce7Var.e3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    ce7Var.e3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                gl.d3(new ca7(ce7Var, j, tLObject));
                return;
        }
    }
}
