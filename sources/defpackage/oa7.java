package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oa7 implements RequestDelegate {
    public final byte a;
    public final fg7 b;
    public final long c;

    public oa7(fg7 fg7Var, long j, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    fg7Var.S3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    fg7Var.W3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    fg7Var.W3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    gl.d3(new fc7(fg7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    fg7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                } else {
                    fg7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 10:
                fg7Var.getMessagesStorage().r1(j);
                return;
            case 11:
                if (tL_error == null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    fg7 fg7Var2 = this.b;
                    ui7 messagesStorage = fg7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    zp3 zp3Var = messagesStorage.a;
                    long j2 = this.c;
                    zp3Var.c(new sg7(messagesStorage, i, j2, (byte) 7));
                    gl.d3(new ft6(fg7Var2, j2, tL_chatOnlines, (byte) 2));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    fg7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new db7(fg7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    fg7Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.e3(new db7(fg7Var, j, (byte) 20), 1000L);
                    return;
                }
                fg7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    fg7Var.getMessagesStorage().r1(j);
                }
                if (tLObject != null) {
                    fg7Var.Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (fg7Var.N0(j3) == null) {
                        fg7Var.e3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    fg7Var.e3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                gl.d3(new fc7(fg7Var, j, tLObject));
                return;
        }
    }
}
