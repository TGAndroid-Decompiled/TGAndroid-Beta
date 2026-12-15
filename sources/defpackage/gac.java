package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gac extends na {
    public final TLRPC.TL_forumTopic c;

    public gac(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, false);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_forumTopic tL_forumTopic;
        if (this == obj) {
            return true;
        }
        if (obj == null || gac.class != obj.getClass()) {
            return false;
        }
        gac gacVar = (gac) obj;
        if (this.a != gacVar.a) {
            return false;
        }
        TLRPC.TL_forumTopic tL_forumTopic2 = this.c;
        if (tL_forumTopic2 == null || (tL_forumTopic = gacVar.c) == null || tL_forumTopic2.id == tL_forumTopic.id) {
            return true;
        }
        return false;
    }
}
