package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j5c extends ka {
    public final TLRPC.TL_forumTopic c;

    public j5c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j5c.class == obj.getClass()) {
            j5c j5cVar = (j5c) obj;
            int i = this.a;
            if (i == j5cVar.a && i == 0 && this.c.id == j5cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
