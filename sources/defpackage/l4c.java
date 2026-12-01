package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l4c extends ja {
    public final TLRPC.TL_forumTopic c;

    public l4c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l4c.class == obj.getClass()) {
            l4c l4cVar = (l4c) obj;
            int i = this.a;
            if (i == l4cVar.a && i == 0 && this.c.id == l4cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
