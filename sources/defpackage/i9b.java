package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i9b {
    public final cm a;
    public qo2 b;

    public i9b(int i, View view) {
        this.a = new cm(pl.M(i), view);
    }

    public final cm a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final cm b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        cm cmVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                qo2 qo2Var = this.b;
                if (qo2Var == null) {
                    qo2Var = new qo2(lvb.e1, lvb.i1);
                }
                this.b = qo2Var;
                cmVar.g(qo2Var, z);
                cmVar.k(null);
                return cmVar;
            } else if (uh3.f(chat.emoji_status) != 0) {
                cmVar.j(uh3.f(chat.emoji_status), z);
                cmVar.k(Integer.valueOf(i));
                return cmVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                qo2 qo2Var2 = this.b;
                if (qo2Var2 == null) {
                    qo2Var2 = new qo2(lvb.e1, lvb.i1);
                }
                this.b = qo2Var2;
                cmVar.g(qo2Var2, z);
                cmVar.k(null);
                return cmVar;
            } else if (uh3.f(user.emoji_status) != 0) {
                cmVar.j(uh3.f(user.emoji_status), z);
                cmVar.k(Integer.valueOf(i));
                return cmVar;
            } else if (user.premium) {
                cmVar.g(qr8.d().e, z);
                cmVar.k(Integer.valueOf(i));
                return cmVar;
            }
        }
        cmVar.g(null, z);
        cmVar.k(null);
        return cmVar;
    }

    public i9b(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
