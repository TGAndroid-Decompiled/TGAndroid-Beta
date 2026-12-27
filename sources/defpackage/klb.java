package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class klb {
    public final nn a;
    public kr2 b;

    public klb(int i, View view) {
        this.a = new nn(an.M(i), view);
    }

    public final nn a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final nn b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        nn nnVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                kr2 kr2Var = this.b;
                if (kr2Var == null) {
                    kr2Var = new kr2(ord.c1, ord.g1);
                }
                this.b = kr2Var;
                nnVar.g(kr2Var, z);
                nnVar.k(null);
                return nnVar;
            } else if (dm3.f(chat.emoji_status) != 0) {
                nnVar.j(dm3.f(chat.emoji_status), z);
                nnVar.k(Integer.valueOf(i));
                return nnVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                kr2 kr2Var2 = this.b;
                if (kr2Var2 == null) {
                    kr2Var2 = new kr2(ord.c1, ord.g1);
                }
                this.b = kr2Var2;
                nnVar.g(kr2Var2, z);
                nnVar.k(null);
                return nnVar;
            } else if (dm3.f(user.emoji_status) != 0) {
                nnVar.j(dm3.f(user.emoji_status), z);
                nnVar.k(Integer.valueOf(i));
                return nnVar;
            } else if (user.premium) {
                nnVar.g(a29.d().e, z);
                nnVar.k(Integer.valueOf(i));
                return nnVar;
            }
        }
        nnVar.g(null, z);
        nnVar.k(null);
        return nnVar;
    }

    public klb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
