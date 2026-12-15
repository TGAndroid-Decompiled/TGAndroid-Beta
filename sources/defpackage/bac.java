package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bac implements d49 {
    public final TLRPC.TL_forumTopic a;
    public final cac b;

    public bac(cac cacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = cacVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void f() {
        fac facVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        facVar.a0(tL_forumTopic.id);
        bm.g3(new gsb(this, tL_forumTopic, (byte) 14), 300L);
    }

    @Override
    public final void b(cy7 cy7Var) {
    }
}
