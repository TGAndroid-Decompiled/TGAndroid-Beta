package defpackage;

import org.telegram.tgnet.TLRPC;
public final class k8c extends na {
    public final TLRPC.TL_forumTopic c;

    public k8c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || k8c.class != obj.getClass()) {
            return false;
        }
        k8c k8cVar = (k8c) obj;
        if (this.a != k8cVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = k8cVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
