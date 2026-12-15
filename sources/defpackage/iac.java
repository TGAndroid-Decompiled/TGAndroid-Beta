package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iac extends na {
    public final TLRPC.TL_forumTopic c;

    public iac(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || iac.class != obj.getClass()) {
            return false;
        }
        iac iacVar = (iac) obj;
        if (this.a != iacVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = iacVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
