package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v4c implements nz8 {
    public final TLRPC.TL_forumTopic a;
    public final w4c b;

    public v4c(w4c w4cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = w4cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void m() {
        z4c z4cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        z4cVar.Y(tL_forumTopic.id);
        gl.e3(new pdb(this, tL_forumTopic, (byte) 22), 300L);
    }

    @Override
    public final void e(zt7 zt7Var) {
    }
}
