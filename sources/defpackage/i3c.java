package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i3c extends ka {
    public final TLRPC.TL_forumTopic c;

    public i3c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i3c.class == obj.getClass()) {
            i3c i3cVar = (i3c) obj;
            int i = this.a;
            if (i == i3cVar.a && i == 0 && this.c.id == i3cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
