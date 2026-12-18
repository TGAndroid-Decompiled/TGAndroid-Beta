package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class p62 implements rvc {
    public final byte a;
    public final w62 b;

    public p62(w62 w62Var, byte b) {
        this.a = b;
        this.b = w62Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        w62 w62Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = w62Var.N;
                if (!w62Var.c0) {
                    w62Var.a0 = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        w62Var.b0 = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        w62Var.V = walletuseraddress.address;
                        w62Var.W = walletuseraddress.public_key;
                    }
                    w62Var.P.a(w62Var.V, user);
                    w62Var.w0();
                    w62Var.m0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!w62Var.c0 && wallettransaction != null) {
                    w62Var.v0 = wallettransaction.fee;
                    w62Var.x0();
                    return;
                }
                return;
        }
    }
}
