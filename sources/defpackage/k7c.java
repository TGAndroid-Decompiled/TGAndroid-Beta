package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k7c extends ka {
    public final TLRPC.TL_forumTopic c;

    public k7c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || k7c.class != obj.getClass()) {
            return false;
        }
        k7c k7cVar = (k7c) obj;
        if (this.a != k7cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = k7cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
