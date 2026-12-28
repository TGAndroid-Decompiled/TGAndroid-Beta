package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.tl.TL_wallet;
public final class i52 implements w7f {
    public final byte a;
    public final m52 b;

    public i52(m52 m52Var, byte b) {
        this.a = b;
        this.b = m52Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        m52 m52Var = this.b;
        switch (b) {
            case 0:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str = (String) obj2;
                if (!m52Var.c0 && wallettransaction != null) {
                    m52Var.v0 = wallettransaction.fee;
                    m52Var.y0();
                    return;
                }
                return;
            default:
                d2d d2dVar = (d2d) obj;
                String str2 = (String) obj2;
                qzc qzcVar = m52Var.N;
                if (!m52Var.c0) {
                    m52Var.a0 = false;
                    if (TextUtils.equals(str2, "WALLET_USER_UNAVAILABLE")) {
                        m52Var.b0 = true;
                    }
                    if (d2dVar != null && d2dVar.user_id == qzcVar.id) {
                        m52Var.V = d2dVar.address;
                        m52Var.W = d2dVar.public_key;
                    }
                    m52Var.P.a(qzcVar, m52Var.V);
                    m52Var.x0();
                    m52Var.n0();
                    return;
                }
                return;
        }
    }
}
