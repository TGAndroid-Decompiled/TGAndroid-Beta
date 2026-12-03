package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tp1 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final s87 h;
    public final TLRPC.TL_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final s87 w;

    public tp1(bw1 bw1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, s87 s87Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, s87 s87Var2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = s87Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = s87Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                bw1 bw1Var = this.b;
                bw1Var.z6(new tp1(bw1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                bw1 bw1Var2 = this.b;
                if (this.c == bw1Var2.ed) {
                    bw1Var2.gd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        bw1Var2.ld = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        yg7.e5(of6.M0(2131752411, null), bw1Var2);
                        bw1Var2.hd = 0;
                        bw1Var2.id = false;
                        bw1Var2.A0.m1();
                        return;
                    }
                    bw1Var2.Pa(bw1Var2.kd, bw1Var2.ld, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
