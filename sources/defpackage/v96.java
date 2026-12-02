package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class v96 implements jic {
    public final byte a;
    public final ca6 b;
    public final String c;

    public v96(ca6 ca6Var, String str, byte b) {
        this.a = b;
        this.b = ca6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        ca6 ca6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ca6Var.c();
                if (passkeys != null) {
                    ca6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        ca6Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                n85 n85Var = (n85) obj;
                String str2 = (String) obj2;
                ca6Var.c();
                if (n85Var == null) {
                    if (str2 == null) {
                        str2 = pf6.M0(2131742549, null);
                    }
                    b41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    s85.D(S.getContext(), ca6Var.b, n85Var, null, S.getResourceProvider(), null, new u96(ca6Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
