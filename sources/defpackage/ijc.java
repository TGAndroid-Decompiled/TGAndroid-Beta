package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ijc implements rb9 {
    public final TLRPC.TL_forumTopic a;
    public final jjc b;

    public ijc(jjc jjcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = jjcVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void i() {
        mjc mjcVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        mjcVar.g0(tL_forumTopic.id);
        cn.h3(new wbc(this, tL_forumTopic, (byte) 6), 300L);
    }

    @Override
    public final void h(h58 h58Var) {
    }
}
