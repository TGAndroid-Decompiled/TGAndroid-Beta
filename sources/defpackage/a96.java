package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class a96 implements ihc {
    public final byte a;
    public final i96 b;
    public final String c;

    public a96(i96 i96Var, String str, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                i96Var.c();
                if (passkeys != null) {
                    i96Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        i96Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                s75 s75Var = (s75) obj;
                String str2 = (String) obj2;
                i96Var.c();
                if (s75Var == null) {
                    if (str2 == null) {
                        str2 = ue6.M0(2131742555, null);
                    }
                    p31.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    x75.D(S.getContext(), i96Var.b, s75Var, null, S.getResourceProvider(), null, new z86(i96Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
