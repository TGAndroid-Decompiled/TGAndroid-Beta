package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uo1 implements Runnable {
    public final byte a;
    public final cv1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final y57 h;
    public final TLRPC.TL_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final y57 w;

    public uo1(cv1 cv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, y57 y57Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, y57 y57Var2, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = y57Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = y57Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cv1 cv1Var = this.b;
                cv1Var.y6(new uo1(cv1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                cv1 cv1Var2 = this.b;
                if (this.c == cv1Var2.bd) {
                    cv1Var2.dd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        cv1Var2.id = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        ce7.f5(sc6.M0(2131752411, null), cv1Var2);
                        cv1Var2.ed = 0;
                        cv1Var2.fd = false;
                        cv1Var2.A0.k1();
                        return;
                    }
                    cv1Var2.Pa(cv1Var2.hd, cv1Var2.id, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
