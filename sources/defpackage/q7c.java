package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q7c extends ma {
    public final TLRPC.TL_forumTopic c;

    public q7c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || q7c.class != obj.getClass()) {
            return false;
        }
        q7c q7cVar = (q7c) obj;
        if (this.a != q7cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = q7cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
