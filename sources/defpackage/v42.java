package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class v42 implements ihc {
    public final byte a;
    public final c52 b;

    public v42(c52 c52Var, byte b) {
        this.a = b;
        this.b = c52Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        c52 c52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = c52Var.K;
                if (!c52Var.W) {
                    c52Var.U = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        c52Var.V = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        c52Var.S = walletuseraddress.address;
                        c52Var.T = walletuseraddress.public_key;
                    }
                    c52Var.M.a(c52Var.S, user);
                    c52Var.w0();
                    c52Var.m0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!c52Var.W && wallettransaction != null) {
                    c52Var.s0 = wallettransaction.fee;
                    c52Var.x0();
                    return;
                }
                return;
        }
    }
}
