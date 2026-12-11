package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class qb6 implements qkc {
    public final byte a;
    public final wb6 b;
    public final String c;

    public qb6(wb6 wb6Var, String str, byte b) {
        this.a = b;
        this.b = wb6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                wb6Var.c();
                if (passkeys != null) {
                    wb6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        wb6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                ga5 ga5Var = (ga5) obj;
                String str2 = (String) obj2;
                wb6Var.c();
                if (ga5Var == null) {
                    if (str2 == null) {
                        str2 = jh6.M0(2131742482, null);
                    }
                    m41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    la5.D(S.getContext(), wb6Var.b, ga5Var, null, S.getResourceProvider(), null, new pb6(wb6Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
