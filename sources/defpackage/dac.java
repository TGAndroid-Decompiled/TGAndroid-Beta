package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dac implements e49 {
    public final TLRPC.TL_forumTopic a;
    public final eac b;

    public dac(eac eacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = eacVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void f() {
        hac hacVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        hacVar.a0(tL_forumTopic.id);
        bm.g3(new apb(this, tL_forumTopic, (byte) 15), 300L);
    }

    @Override
    public final void b(dy7 dy7Var) {
    }
}
