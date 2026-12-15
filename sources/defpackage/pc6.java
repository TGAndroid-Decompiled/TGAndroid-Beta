package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class pc6 implements smc {
    public final byte a;
    public final vc6 b;
    public final String c;

    public pc6(vc6 vc6Var, String str, byte b) {
        this.a = b;
        this.b = vc6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        vc6 vc6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                vc6Var.c();
                if (passkeys != null) {
                    vc6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        vc6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                ab5 ab5Var = (ab5) obj;
                String str2 = (String) obj2;
                vc6Var.c();
                if (ab5Var == null) {
                    if (str2 == null) {
                        str2 = ii6.M0(2131742462, null);
                    }
                    m41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    fb5.D(S.getContext(), vc6Var.b, ab5Var, null, S.getResourceProvider(), null, new oc6(vc6Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
