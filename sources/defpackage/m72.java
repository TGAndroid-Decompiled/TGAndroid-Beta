package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class m72 implements dyc {
    public final byte a;
    public final t72 b;

    public m72(t72 t72Var, byte b) {
        this.a = b;
        this.b = t72Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        t72 t72Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = t72Var.N;
                if (!t72Var.c0) {
                    t72Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        t72Var.b0 = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        t72Var.V = walletuseraddress.address;
                        t72Var.W = walletuseraddress.public_key;
                    }
                    t72Var.P.a(t72Var.V, user);
                    t72Var.x0();
                    t72Var.m0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!t72Var.c0 && wallettransaction != null) {
                    t72Var.v0 = wallettransaction.fee;
                    t72Var.y0();
                    return;
                }
                return;
        }
    }
}
