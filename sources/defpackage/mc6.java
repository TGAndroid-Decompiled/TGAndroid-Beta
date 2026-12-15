package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class mc6 implements jmc {
    public final byte a;
    public final sc6 b;
    public final String c;

    public mc6(sc6 sc6Var, String str, byte b) {
        this.a = b;
        this.b = sc6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                sc6Var.c();
                if (passkeys != null) {
                    sc6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        sc6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                xa5 xa5Var = (xa5) obj;
                String str2 = (String) obj2;
                sc6Var.c();
                if (xa5Var == null) {
                    if (str2 == null) {
                        str2 = fi6.M0(2131742462, null);
                    }
                    m41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    cb5.D(S.getContext(), sc6Var.b, xa5Var, null, S.getResourceProvider(), null, new lc6(sc6Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
