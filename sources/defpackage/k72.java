package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class k72 implements vwc {
    public final byte a;
    public final r72 b;

    public k72(r72 r72Var, byte b) {
        this.a = b;
        this.b = r72Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        r72 r72Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = r72Var.N;
                if (!r72Var.c0) {
                    r72Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        r72Var.b0 = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        r72Var.V = walletuseraddress.address;
                        r72Var.W = walletuseraddress.public_key;
                    }
                    r72Var.P.a(r72Var.V, user);
                    r72Var.x0();
                    r72Var.m0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!r72Var.c0 && wallettransaction != null) {
                    r72Var.v0 = wallettransaction.fee;
                    r72Var.y0();
                    return;
                }
                return;
        }
    }
}
