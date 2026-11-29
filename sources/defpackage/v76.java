package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class v76 implements kfc {
    public final byte a;
    public final c86 b;
    public final String c;

    public v76(c86 c86Var, String str, byte b) {
        this.a = b;
        this.b = c86Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                c86Var.c();
                if (passkeys != null) {
                    c86Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        c86Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                n65 n65Var = (n65) obj;
                String str2 = (String) obj2;
                c86Var.c();
                if (n65Var == null) {
                    if (str2 == null) {
                        str2 = nd6.M0(2131742590, null);
                    }
                    d41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    s65.D(S.getContext(), c86Var.b, n65Var, null, S.getResourceProvider(), null, new u76(c86Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
