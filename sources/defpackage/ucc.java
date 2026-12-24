package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ucc implements a69 {
    public final TLRPC.TL_forumTopic a;
    public final vcc b;

    public ucc(vcc vccVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = vccVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void h() {
        ycc yccVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        yccVar.Z(tL_forumTopic.id);
        bm.h3(new ijb(this, tL_forumTopic, (byte) 26), 300L);
    }

    @Override
    public final void b(iz7 iz7Var) {
    }
}
