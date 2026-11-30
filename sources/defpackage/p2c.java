package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p2c extends ja {
    public final TLRPC.TL_forumTopic c;

    public p2c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || p2c.class != obj.getClass()) {
            return false;
        }
        p2c p2cVar = (p2c) obj;
        if (this.a != p2cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = p2cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
