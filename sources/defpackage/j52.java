package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class j52 implements jic {
    public final byte a;
    public final q52 b;

    public j52(q52 q52Var, byte b) {
        this.a = b;
        this.b = q52Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        q52 q52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                String str = (String) obj2;
                TLRPC.User user = q52Var.K;
                if (!q52Var.W) {
                    q52Var.U = false;
                    if (TextUtils.equals(str, "WALLET_USER_UNAVAILABLE")) {
                        q52Var.V = true;
                    }
                    if (walletuseraddress != null && walletuseraddress.user_id == user.id) {
                        q52Var.S = walletuseraddress.address;
                        q52Var.T = walletuseraddress.public_key;
                    }
                    q52Var.M.a(q52Var.S, user);
                    q52Var.w0();
                    q52Var.m0();
                    return;
                }
                return;
            default:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (!q52Var.W && wallettransaction != null) {
                    q52Var.s0 = wallettransaction.fee;
                    q52Var.x0();
                    return;
                }
                return;
        }
    }
}
