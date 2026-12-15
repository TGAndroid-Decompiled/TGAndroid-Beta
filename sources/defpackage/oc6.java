package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class oc6 implements qmc {
    public final byte a;
    public final uc6 b;
    public final String c;

    public oc6(uc6 uc6Var, String str, byte b) {
        this.a = b;
        this.b = uc6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        uc6 uc6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                uc6Var.c();
                if (passkeys != null) {
                    uc6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        uc6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                za5 za5Var = (za5) obj;
                String str2 = (String) obj2;
                uc6Var.c();
                if (za5Var == null) {
                    if (str2 == null) {
                        str2 = hi6.M0(2131742462, null);
                    }
                    m41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    eb5.D(S.getContext(), uc6Var.b, za5Var, null, S.getResourceProvider(), null, new nc6(uc6Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
