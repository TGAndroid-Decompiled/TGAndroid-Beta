package defpackage;

import org.telegram.tgnet.TLRPC;
public final class q4c extends ja {
    public final TLRPC.TL_forumTopic c;

    public q4c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q4c.class == obj.getClass()) {
            q4c q4cVar = (q4c) obj;
            int i = this.a;
            if (i == q4cVar.a && i == 0 && this.c.id == q4cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
