package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class n52 implements vmc {
    public final byte a;
    public final u52 b;

    public n52(u52 u52Var, byte b) {
        this.a = b;
        this.b = u52Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        u52 u52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = u52Var.K;
                if (!u52Var.W) {
                    u52Var.U = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        u52Var.V = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        u52Var.S = walletuseraddress.address;
                        u52Var.T = walletuseraddress.public_key;
                    }
                    u52Var.M.a(u52Var.S, user);
                    u52Var.x0();
                    u52Var.n0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!u52Var.W && wallettransaction != null) {
                    u52Var.s0 = wallettransaction.fee;
                    u52Var.y0();
                    return;
                }
                return;
        }
    }
}
