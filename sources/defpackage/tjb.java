package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tjb {
    public final pm a;
    public pq2 b;

    public tjb(int i, View view) {
        this.a = new pm(cm.M(i), view);
    }

    public final pm a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final pm b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        pm pmVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                pq2 pq2Var = this.b;
                if (pq2Var == null) {
                    pq2Var = new pq2(j6c.c1, j6c.g1);
                }
                this.b = pq2Var;
                pmVar.g(pq2Var, z);
                pmVar.k(null);
                return pmVar;
            } else if (gl3.f(chat.emoji_status) != 0) {
                pmVar.j(gl3.f(chat.emoji_status), z);
                pmVar.k(Integer.valueOf(i));
                return pmVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                pq2 pq2Var2 = this.b;
                if (pq2Var2 == null) {
                    pq2Var2 = new pq2(j6c.c1, j6c.g1);
                }
                this.b = pq2Var2;
                pmVar.g(pq2Var2, z);
                pmVar.k(null);
                return pmVar;
            } else if (gl3.f(user.emoji_status) != 0) {
                pmVar.j(gl3.f(user.emoji_status), z);
                pmVar.k(Integer.valueOf(i));
                return pmVar;
            } else if (user.premium) {
                pmVar.g(q09.d().e, z);
                pmVar.k(Integer.valueOf(i));
                return pmVar;
            }
        }
        pmVar.g(null, z);
        pmVar.k(null);
        return pmVar;
    }

    public tjb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
