package defpackage;

import org.telegram.tgnet.TLRPC;
public final class og7 {
    public final long a;
    public final TLRPC.TL_messageReactions b;
    public final TLRPC.TL_messageReactions c;

    public og7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = y57.Q1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
