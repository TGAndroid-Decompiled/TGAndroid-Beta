package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a5c implements rz8 {
    public final TLRPC.TL_forumTopic a;
    public final b5c b;

    public a5c(b5c b5cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = b5cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void m() {
        e5c e5cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        e5cVar.Z(tL_forumTopic.id);
        gl.e3(new pdb(this, tL_forumTopic, (byte) 23), 300L);
    }

    @Override
    public final void e(du7 du7Var) {
    }
}
