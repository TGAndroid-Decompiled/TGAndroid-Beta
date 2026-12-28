package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nue extends la {
    public final TLRPC.TL_forumTopic c;

    public nue(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && nue.class == obj.getClass()) {
            nue nueVar = (nue) obj;
            int i = this.a;
            if (i == nueVar.a && i == 0 && this.c.id == nueVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
