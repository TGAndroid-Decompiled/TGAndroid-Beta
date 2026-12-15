package defpackage;

import org.telegram.tgnet.TLRPC;
public final class s9c extends na {
    public final TLRPC.TL_forumTopic c;

    public s9c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s9c.class == obj.getClass()) {
            s9c s9cVar = (s9c) obj;
            int i = this.a;
            if (i == s9cVar.a && i == 0 && this.c.id == s9cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
