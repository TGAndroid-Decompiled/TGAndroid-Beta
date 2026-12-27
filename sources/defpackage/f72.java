package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class f72 implements jhe {
    public final byte a;
    public final m72 b;

    public f72(m72 m72Var, byte b) {
        this.a = b;
        this.b = m72Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        m72 m72Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = m72Var.N;
                if (!m72Var.c0) {
                    m72Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        m72Var.b0 = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        m72Var.V = walletuseraddress.address;
                        m72Var.W = walletuseraddress.public_key;
                    }
                    m72Var.P.a(m72Var.V, user);
                    m72Var.x0();
                    m72Var.n0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!m72Var.c0 && wallettransaction != null) {
                    m72Var.v0 = wallettransaction.fee;
                    m72Var.y0();
                    return;
                }
                return;
        }
    }
}
