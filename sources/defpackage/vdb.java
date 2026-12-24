package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vdb {
    public final om a;
    public jp2 b;

    public vdb(int i, View view) {
        this.a = new om(bm.M(i), view);
    }

    public final om a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final om b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        om omVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                jp2 jp2Var = this.b;
                if (jp2Var == null) {
                    jp2Var = new jp2(p0c.c1, p0c.g1);
                }
                this.b = jp2Var;
                omVar.g(jp2Var, z);
                omVar.k(null);
                return omVar;
            } else if (qi3.f(chat.emoji_status) != 0) {
                omVar.j(qi3.f(chat.emoji_status), z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                jp2 jp2Var2 = this.b;
                if (jp2Var2 == null) {
                    jp2Var2 = new jp2(p0c.c1, p0c.g1);
                }
                this.b = jp2Var2;
                omVar.g(jp2Var2, z);
                omVar.k(null);
                return omVar;
            } else if (qi3.f(user.emoji_status) != 0) {
                omVar.j(qi3.f(user.emoji_status), z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            } else if (user.premium) {
                omVar.g(pv8.d().e, z);
                omVar.k(Integer.valueOf(i));
                return omVar;
            }
        }
        omVar.g(null, z);
        omVar.k(null);
        return omVar;
    }

    public vdb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
