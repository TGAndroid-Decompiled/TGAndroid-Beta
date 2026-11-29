package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m2c extends ka {
    public final TLRPC.TL_forumTopic c;

    public m2c(int i, TLRPC.TL_forumTopic tL_forumTopic) {
        super(i, true);
        this.c = tL_forumTopic;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m2c.class == obj.getClass()) {
            m2c m2cVar = (m2c) obj;
            int i = this.a;
            if (i == m2cVar.a && i == 0 && this.c.id == m2cVar.c.id) {
                return true;
            }
        }
        return false;
    }
}
