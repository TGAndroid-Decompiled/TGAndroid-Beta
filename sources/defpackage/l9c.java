package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l9c extends na {
    public final TLRPC.TL_forumTopic c;

    public l9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l9c.class == obj.getClass()) {
            l9c l9cVar = (l9c) obj;
            int i = this.a;
            if (i == l9cVar.a && i == 0 && this.c.id == l9cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
