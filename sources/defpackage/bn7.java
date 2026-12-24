package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bn7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public bn7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = fc7.U1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
