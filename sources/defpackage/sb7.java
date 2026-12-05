package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sb7 implements RequestDelegate {
    public final byte a;
    public final kh7 b;
    public final long c;

    public sb7(kh7 kh7Var, long j, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                if (tLObject instanceof TLRPC.TL_channels_channelParticipants) {
                    kh7Var.T3(j, (TLRPC.TL_channels_channelParticipants) tLObject);
                    return;
                }
                return;
            case 1:
                if (tL_error == null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 2:
                if (tL_error == null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 3:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
                    kh7Var.X3(tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
                }
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 4:
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 5:
                if (tL_error == null) {
                    TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages2 = (TLRPC.TL_messages_affectedMessages) tLObject;
                    kh7Var.X3(tL_messages_affectedMessages2.pts, -1, tL_messages_affectedMessages2.pts_count);
                }
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 6:
                if (tL_error == null) {
                    pl.e3(new jd7(kh7Var, tLObject, j));
                    return;
                }
                return;
            case 7:
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                } else {
                    kh7Var.getClass();
                    return;
                }
            case 8:
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                } else {
                    kh7Var.getClass();
                    return;
                }
            case 9:
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 10:
                kh7Var.getMessagesStorage().s1(j);
                return;
            case 11:
                if (tL_error == null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 12:
                if (tLObject != null) {
                    TLRPC.TL_chatOnlines tL_chatOnlines = (TLRPC.TL_chatOnlines) tLObject;
                    kh7 kh7Var2 = this.b;
                    ak7 messagesStorage = kh7Var2.getMessagesStorage();
                    int i = tL_chatOnlines.onlines;
                    vq3 vq3Var = messagesStorage.a;
                    long j2 = this.c;
                    vq3Var.b(new bi7(messagesStorage, i, j2, (byte) 7));
                    pl.e3(new ku6(kh7Var2, j2, tL_chatOnlines, (byte) 2));
                    return;
                }
                return;
            case 13:
                if (tL_error == null) {
                    kh7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.f3(new hc7(kh7Var, j, (byte) 21), 1000L);
                    return;
                }
                return;
            case 14:
                if (tL_error == null) {
                    kh7Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    pl.f3(new hc7(kh7Var, j, (byte) 20), 1000L);
                    return;
                }
                kh7Var.getClass();
                return;
            case 15:
                if (j != 0) {
                    kh7Var.getMessagesStorage().s1(j);
                }
                if (tLObject != null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
            case 16:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j3 = -j;
                    if (kh7Var.N0(j3) == null) {
                        kh7Var.e3(0, j3, true);
                        return;
                    }
                    return;
                } else if (tL_error != null && tL_error.code == 400) {
                    kh7Var.e3(0, -j, true);
                    return;
                } else {
                    return;
                }
            default:
                pl.e3(new jd7(kh7Var, j, tLObject));
                return;
        }
    }
}
