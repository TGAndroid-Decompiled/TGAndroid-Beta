package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getDiscussionMessage;
public final class rr1 implements Runnable {
    public final byte a;
    public final wx1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final qh7 h;
    public final TLMethod_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final qh7 w;

    public rr1(wx1 wx1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, qh7 qh7Var, TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, qh7 qh7Var2, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = qh7Var;
        this.n = tLMethod_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = qh7Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                wx1 wx1Var = this.b;
                wx1Var.F6(new rr1(wx1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                wx1 wx1Var2 = this.b;
                if (this.c == wx1Var2.ud) {
                    wx1Var2.wd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        wx1Var2.Bd = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        cq7.l5(uo6.M0(2131752381, null), wx1Var2);
                        wx1Var2.xd = 0;
                        wx1Var2.yd = false;
                        wx1Var2.E0.n1();
                        return;
                    }
                    wx1Var2.Xa(wx1Var2.Ad, wx1Var2.Bd, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
