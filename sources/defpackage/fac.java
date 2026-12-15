package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fac implements g49 {
    public final TLRPC.TL_forumTopic a;
    public final gac b;

    public fac(gac gacVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = gacVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void f() {
        jac jacVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        jacVar.a0(tL_forumTopic.id);
        bm.g3(new cpb(this, tL_forumTopic, (byte) 15), 300L);
    }

    @Override
    public final void b(fy7 fy7Var) {
    }
}
