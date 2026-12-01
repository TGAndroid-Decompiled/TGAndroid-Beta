package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d5c extends ja {
    public final TLRPC.TL_forumTopic c;

    public d5c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || d5c.class != obj.getClass()) {
            return false;
        }
        d5c d5cVar = (d5c) obj;
        if (this.a != d5cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = d5cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
