package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class e42 implements ggc {
    public final byte a;
    public final m42 b;

    public e42(m42 m42Var, byte b) {
        this.a = b;
        this.b = m42Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        m42 m42Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = m42Var.r;
                if (!m42Var.L) {
                    m42Var.J = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        m42Var.K = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        m42Var.H = walletuseraddress.address;
                        m42Var.I = walletuseraddress.public_key;
                    }
                    m42Var.w.a(m42Var.H, user);
                    m42Var.i0();
                    m42Var.Y();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!m42Var.L && wallettransaction != null) {
                    m42Var.h0 = wallettransaction.fee;
                    m42Var.j0();
                    return;
                }
                return;
        }
    }
}
