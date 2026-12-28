package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ul7 {
    public final long a;
    public final qfc b;
    public final qfc c;

    public ul7(long j, TLRPC.Message message, TLRPC.Message message2) {
        this.a = xa7.Y1(j, message2);
        this.b = message.reactions;
        this.c = message2.reactions;
    }
}
