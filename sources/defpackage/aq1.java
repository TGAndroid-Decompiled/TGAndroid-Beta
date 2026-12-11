package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aq1 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final ca7 h;
    public final TLRPC.TL_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final ca7 w;

    public aq1(hw1 hw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, ca7 ca7Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, ca7 ca7Var2, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = ca7Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = ca7Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                hw1 hw1Var = this.b;
                hw1Var.A6(new aq1(hw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                hw1 hw1Var2 = this.b;
                if (this.c == hw1Var2.nd) {
                    hw1Var2.pd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        hw1Var2.ud = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        li7.g5(jh6.M0(2131752413, null), hw1Var2);
                        hw1Var2.qd = 0;
                        hw1Var2.rd = false;
                        hw1Var2.A0.m1();
                        return;
                    }
                    hw1Var2.Qa(hw1Var2.td, hw1Var2.ud, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
