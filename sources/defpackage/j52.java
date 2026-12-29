package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;
public final class j52 implements nbf {
    public final byte a;
    public final n52 b;

    public j52(n52 n52Var, byte b) {
        this.a = b;
        this.b = n52Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        n52 n52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!n52Var.c0 && wallettransaction != null) {
                    n52Var.v0 = wallettransaction.fee;
                    n52Var.y0();
                    return;
                }
                return;
            default:
                x4d x4dVar = (x4d) obj;
                String str2 = (String) obj2;
                k2d k2dVar = n52Var.N;
                if (!n52Var.c0) {
                    n52Var.a0 = false;
                    if (TextUtils.equals(str2, "WALLET_USER_UNAVAILABLE")) {
                        n52Var.b0 = true;
                    }
                    if (x4dVar != null && x4dVar.user_id == k2dVar.id) {
                        n52Var.V = x4dVar.address;
                        n52Var.W = x4dVar.public_key;
                    }
                    n52Var.P.a(k2dVar, n52Var.V);
                    n52Var.x0();
                    n52Var.n0();
                    return;
                }
                return;
        }
    }
}
