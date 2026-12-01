package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gp1 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final a87 h;
    public final TLRPC.TL_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final a87 w;

    public gp1(ov1 ov1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, a87 a87Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, a87 a87Var2, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = a87Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = a87Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ov1 ov1Var = this.b;
                ov1Var.y6(new gp1(ov1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                ov1 ov1Var2 = this.b;
                if (this.c == ov1Var2.ed) {
                    ov1Var2.gd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        ov1Var2.ld = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        fg7.f5(ve6.M0(2131752411, null), ov1Var2);
                        ov1Var2.hd = 0;
                        ov1Var2.id = false;
                        ov1Var2.A0.l1();
                        return;
                    }
                    ov1Var2.Oa(ov1Var2.kd, ov1Var2.ld, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
