package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b5c extends ja {
    public final TLRPC.TL_forumTopic c;

    public b5c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || b5c.class != obj.getClass()) {
            return false;
        }
        b5c b5cVar = (b5c) obj;
        if (this.a != b5cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = b5cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
