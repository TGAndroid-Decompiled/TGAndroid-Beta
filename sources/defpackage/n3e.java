package defpackage;

import org.telegram.tgnet.TLRPC;
public final class n3e extends na {
    public final TLRPC.TL_forumTopic c;

    public n3e(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n3e.class == obj.getClass()) {
            n3e n3eVar = (n3e) obj;
            int i = this.a;
            if (i == n3eVar.a && i == 0 && this.c.id == n3eVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
