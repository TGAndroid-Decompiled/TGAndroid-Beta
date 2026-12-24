package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getDiscussionMessage;
public final class tr1 implements Runnable {
    public final byte a;
    public final yx1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final fi7 h;
    public final TLMethod_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final fi7 w;

    public tr1(yx1 yx1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, fi7 fi7Var, TLMethod_messages_getDiscussionMessage tLMethod_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, fi7 fi7Var2, byte b) {
        this.a = b;
        this.b = yx1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = fi7Var;
        this.n = tLMethod_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = fi7Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yx1 yx1Var = this.b;
                yx1Var.F6(new tr1(yx1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                yx1 yx1Var2 = this.b;
                if (this.c == yx1Var2.ud) {
                    yx1Var2.wd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        yx1Var2.Bd = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        pq7.k5(xo6.M0(2131752381, null), yx1Var2);
                        yx1Var2.xd = 0;
                        yx1Var2.yd = false;
                        yx1Var2.E0.n1();
                        return;
                    }
                    yx1Var2.Wa(yx1Var2.Ad, yx1Var2.Bd, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
