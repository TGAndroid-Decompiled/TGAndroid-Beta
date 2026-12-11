package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s7c extends ma {
    public final TLRPC.TL_forumTopic c;

    public s7c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s7c.class == obj.getClass()) {
            s7c s7cVar = (s7c) obj;
            int i = this.a;
            if (i == s7cVar.a && i == 0 && this.c.id == s7cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
