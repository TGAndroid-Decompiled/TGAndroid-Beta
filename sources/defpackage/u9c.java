package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u9c extends na {
    public final TLRPC.TL_forumTopic c;

    public u9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u9c.class == obj.getClass()) {
            u9c u9cVar = (u9c) obj;
            int i = this.a;
            if (i == u9cVar.a && i == 0 && this.c.id == u9cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
