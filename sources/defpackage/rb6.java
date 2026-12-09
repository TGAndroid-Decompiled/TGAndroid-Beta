package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class rb6 implements zkc {
    public final byte a;
    public final xb6 b;
    public final String c;

    public rb6(xb6 xb6Var, String str, byte b) {
        this.a = b;
        this.b = xb6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                xb6Var.c();
                if (passkeys != null) {
                    xb6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        xb6Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                ha5 ha5Var = (ha5) obj;
                String str2 = (String) obj2;
                xb6Var.c();
                if (ha5Var == null) {
                    if (str2 == null) {
                        str2 = kh6.M0(2131742496, null);
                    }
                    m41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    ma5.D(S.getContext(), xb6Var.b, ha5Var, null, S.getResourceProvider(), null, new qb6(xb6Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
