package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vkc extends na {
    public final TLRPC.TL_forumTopic c;

    public vkc(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || vkc.class != obj.getClass()) {
            return false;
        }
        vkc vkcVar = (vkc) obj;
        if (this.a != vkcVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = vkcVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
