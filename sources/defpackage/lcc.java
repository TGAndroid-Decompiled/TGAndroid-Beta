package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lcc extends na {
    public final TLRPC.TL_forumTopic c;

    public lcc(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && lcc.class == obj.getClass()) {
            lcc lccVar = (lcc) obj;
            int i = this.a;
            if (i == lccVar.a && i == 0 && this.c.id == lccVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
