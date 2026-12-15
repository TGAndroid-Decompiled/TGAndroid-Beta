package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eac extends na {
    public final TLRPC.TL_forumTopic c;

    public eac(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || eac.class != obj.getClass()) {
            return false;
        }
        eac eacVar = (eac) obj;
        if (this.a != eacVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = eacVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
