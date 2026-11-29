package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sp1 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final int c;
    public final TLObject d;
    public final TLRPC.TL_error e;
    public final int f;
    public final s67 h;
    public final TLRPC.TL_messages_getDiscussionMessage n;
    public final TLRPC.Chat r;
    public final int s;
    public final s67 w;

    public sp1(zv1 zv1Var, int i, TLObject tLObject, TLRPC.TL_error tL_error, int i2, s67 s67Var, TLRPC.TL_messages_getDiscussionMessage tL_messages_getDiscussionMessage, TLRPC.Chat chat, int i3, s67 s67Var2, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
        this.d = tLObject;
        this.e = tL_error;
        this.f = i2;
        this.h = s67Var;
        this.n = tL_messages_getDiscussionMessage;
        this.r = chat;
        this.s = i3;
        this.w = s67Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                zv1 zv1Var = this.b;
                zv1Var.z6(new sp1(zv1Var, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, (byte) 1));
                return;
            default:
                zv1 zv1Var2 = this.b;
                if (this.c == zv1Var2.dd) {
                    zv1Var2.fd = -1;
                    TLObject tLObject = this.d;
                    if (tLObject != null) {
                        zv1Var2.kd = (TLRPC.messages_Messages) tLObject;
                    } else if ("CHANNEL_PRIVATE".equals(this.e.text)) {
                        ye7.g5(nd6.M0(2131752387, null), zv1Var2);
                        zv1Var2.gd = 0;
                        zv1Var2.hd = false;
                        zv1Var2.A0.j1();
                        return;
                    }
                    zv1Var2.Qa(zv1Var2.jd, zv1Var2.kd, this.f, this.h, this.n, this.r, this.s, this.w);
                    return;
                }
                return;
        }
    }
}
