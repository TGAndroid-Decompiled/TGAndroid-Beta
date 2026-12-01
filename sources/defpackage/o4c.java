package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o4c extends ja {
    public final TLRPC.TL_forumTopic c;

    public o4c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o4c.class == obj.getClass()) {
            o4c o4cVar = (o4c) obj;
            int i = this.a;
            if (i == o4cVar.a && i == 0 && this.c.id == o4cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
