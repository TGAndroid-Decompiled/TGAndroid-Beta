package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iab {
    public final nm a;
    public zo2 b;

    public iab(int i, View view) {
        this.a = new nm(am.M(i), view);
    }

    public final nm a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final nm b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        nm nmVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                zo2 zo2Var = this.b;
                if (zo2Var == null) {
                    zo2Var = new zo2(jwb.e1, jwb.i1);
                }
                this.b = zo2Var;
                nmVar.g(zo2Var, z);
                nmVar.k(null);
                return nmVar;
            } else if (fi3.f(chat.emoji_status) != 0) {
                nmVar.j(fi3.f(chat.emoji_status), z);
                nmVar.k(Integer.valueOf(i));
                return nmVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                zo2 zo2Var2 = this.b;
                if (zo2Var2 == null) {
                    zo2Var2 = new zo2(jwb.e1, jwb.i1);
                }
                this.b = zo2Var2;
                nmVar.g(zo2Var2, z);
                nmVar.k(null);
                return nmVar;
            } else if (fi3.f(user.emoji_status) != 0) {
                nmVar.j(fi3.f(user.emoji_status), z);
                nmVar.k(Integer.valueOf(i));
                return nmVar;
            } else if (user.premium) {
                nmVar.g(ss8.d().e, z);
                nmVar.k(Integer.valueOf(i));
                return nmVar;
            }
        }
        nmVar.g(null, z);
        nmVar.k(null);
        return nmVar;
    }

    public iab(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
