package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e8c extends ma {
    public final TLRPC.TL_forumTopic c;

    public e8c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || e8c.class != obj.getClass()) {
            return false;
        }
        e8c e8cVar = (e8c) obj;
        if (this.a != e8cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = e8cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
