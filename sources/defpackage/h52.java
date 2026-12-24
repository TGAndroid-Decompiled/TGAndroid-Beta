package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class h52 implements vpc {
    public final byte a;
    public final o52 b;

    public h52(o52 o52Var, byte b) {
        this.a = b;
        this.b = o52Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        o52 o52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = o52Var.K;
                if (!o52Var.W) {
                    o52Var.U = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        o52Var.V = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        o52Var.S = walletuseraddress.address;
                        o52Var.T = walletuseraddress.public_key;
                    }
                    o52Var.M.a(o52Var.S, user);
                    o52Var.x0();
                    o52Var.m0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!o52Var.W && wallettransaction != null) {
                    o52Var.s0 = wallettransaction.fee;
                    o52Var.y0();
                    return;
                }
                return;
        }
    }
}
