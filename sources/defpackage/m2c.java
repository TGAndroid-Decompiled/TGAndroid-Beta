package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m2c implements ex8 {
    public final TLRPC.TL_forumTopic a;
    public final n2c b;

    public m2c(n2c n2cVar, TLRPC.TL_forumTopic tL_forumTopic) {
        this.b = n2cVar;
        this.a = tL_forumTopic;
    }

    @Override
    public final void l() {
        q2c q2cVar = this.b.a;
        TLRPC.TL_forumTopic tL_forumTopic = this.a;
        q2cVar.X(tL_forumTopic.id);
        gl.e3(new pbb(this, tL_forumTopic, (byte) 21), 300L);
    }

    @Override
    public final void i(qr7 qr7Var) {
    }
}
