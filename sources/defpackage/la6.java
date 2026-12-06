package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class la6 implements fkc {
    public final byte a;
    public final sa6 b;
    public final String c;

    public la6(sa6 sa6Var, String str, byte b) {
        this.a = b;
        this.b = sa6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        sa6 sa6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                sa6Var.c();
                if (passkeys != null) {
                    sa6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        sa6Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                c95 c95Var = (c95) obj;
                String str2 = (String) obj2;
                sa6Var.c();
                if (c95Var == null) {
                    if (str2 == null) {
                        str2 = fg6.M0(2131742505, null);
                    }
                    h41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    h95.D(S.getContext(), sa6Var.b, c95Var, null, S.getResourceProvider(), null, new ka6(sa6Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
