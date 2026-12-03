package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class u96 implements iic {
    public final byte a;
    public final ba6 b;
    public final String c;

    public u96(ba6 ba6Var, String str, byte b) {
        this.a = b;
        this.b = ba6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        ba6 ba6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ba6Var.c();
                if (passkeys != null) {
                    ba6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        ba6Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                m85 m85Var = (m85) obj;
                String str2 = (String) obj2;
                ba6Var.c();
                if (m85Var == null) {
                    if (str2 == null) {
                        str2 = of6.M0(2131742549, null);
                    }
                    b41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    r85.D(S.getContext(), ba6Var.b, m85Var, null, S.getResourceProvider(), null, new t96(ba6Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
