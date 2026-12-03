package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i5c extends ka {
    public final TLRPC.TL_forumTopic c;

    public i5c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i5c.class == obj.getClass()) {
            i5c i5cVar = (i5c) obj;
            int i = this.a;
            if (i == i5cVar.a && i == 0 && this.c.id == i5cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
