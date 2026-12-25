package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class skb {
    public final pn a;
    public qr2 b;

    public skb(int i, View view) {
        this.a = new pn(cn.M(i), view);
    }

    public final pn a(TLObject tLObject, int i, boolean z) {
        if (tLObject instanceof TLRPC.User) {
            return b((TLRPC.User) tLObject, null, i, z);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return b(null, (TLRPC.Chat) tLObject, i, z);
        }
        return b(null, null, i, z);
    }

    public final pn b(TLRPC.User user, TLRPC.Chat chat, int i, boolean z) {
        pn pnVar = this.a;
        if (chat != null) {
            if (chat.verified) {
                qr2 qr2Var = this.b;
                if (qr2Var == null) {
                    qr2Var = new qr2(d7c.c1, d7c.g1);
                }
                this.b = qr2Var;
                pnVar.g(qr2Var, z);
                pnVar.k(null);
                return pnVar;
            } else if (im3.f(chat.emoji_status) != 0) {
                pnVar.j(im3.f(chat.emoji_status), z);
                pnVar.k(Integer.valueOf(i));
                return pnVar;
            }
        }
        if (user != null) {
            if (user.verified) {
                qr2 qr2Var2 = this.b;
                if (qr2Var2 == null) {
                    qr2Var2 = new qr2(d7c.c1, d7c.g1);
                }
                this.b = qr2Var2;
                pnVar.g(qr2Var2, z);
                pnVar.k(null);
                return pnVar;
            } else if (im3.f(user.emoji_status) != 0) {
                pnVar.j(im3.f(user.emoji_status), z);
                pnVar.k(Integer.valueOf(i));
                return pnVar;
            } else if (user.premium) {
                pnVar.g(e19.d().e, z);
                pnVar.k(Integer.valueOf(i));
                return pnVar;
            }
        }
        pnVar.g(null, z);
        pnVar.k(null);
        return pnVar;
    }

    public skb(FrameLayout frameLayout) {
        this(18, frameLayout);
    }
}
