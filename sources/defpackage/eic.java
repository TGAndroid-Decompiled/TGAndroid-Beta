package defpackage;

import org.telegram.tgnet.TLRPC;
public final class eic extends na {
    public final TLRPC.TL_forumTopic c;

    public eic(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eic.class == obj.getClass()) {
            eic eicVar = (eic) obj;
            int i = this.a;
            if (i == eicVar.a && i == 0 && this.c.id == eicVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
