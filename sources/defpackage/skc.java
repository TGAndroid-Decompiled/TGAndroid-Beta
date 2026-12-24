package defpackage;

import org.telegram.tgnet.TLRPC;
public final class skc implements qc9 {
    public final TLRPC.TL_forumTopic a;
    public final tkc b;

    public skc(tkc tkcVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = tkcVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void i() {
        wkc wkcVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        wkcVar.g0(tL_forumTopic.id);
        cn.h3(new y9c(this, tL_forumTopic, (byte) 10), 300L);
    }

    @Override
    public final void h(v58 v58Var) {
    }
}
