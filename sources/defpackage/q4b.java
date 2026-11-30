package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q4b {
    public final tl a;
    public in2 b;

    public q4b(int i, View view) {
        this.a = new tl(gl.M(i), view);
    }

    public final tl a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final tl b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        tl tlVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                in2 in2Var = this.b;
                if (in2Var == null) {
                    in2Var = new in2(pqb.e1, pqb.i1);
                }
                this.b = in2Var;
                tlVar.g(in2Var, z);
                tlVar.k(null);
                return tlVar;
            } else if (fg3.f(chat.emoji_status) != 0) {
                tlVar.j(fg3.f(chat.emoji_status), z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                in2 in2Var2 = this.b;
                if (in2Var2 == null) {
                    in2Var2 = new in2(pqb.e1, pqb.i1);
                }
                this.b = in2Var2;
                tlVar.g(in2Var2, z);
                tlVar.k(null);
                return tlVar;
            } else if (fg3.f(user.emoji_status) != 0) {
                tlVar.j(fg3.f(user.emoji_status), z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            } else if (user.premium) {
                tlVar.g(en8.d().e, z);
                tlVar.k(Integer.valueOf(i));
                return tlVar;
            }
        }
        tlVar.g(null, z);
        tlVar.k(null);
        return tlVar;
    }

    public q4b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
