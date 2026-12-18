package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class vh6 implements rvc {
    public final byte a;
    public final bi6 b;
    public final String c;

    public vh6(bi6 bi6Var, String str, byte b) {
        this.a = b;
        this.b = bi6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                bi6Var.c();
                if (passkeys != null) {
                    bi6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        bi6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                rf5 rf5Var = (rf5) obj;
                String str2 = (String) obj2;
                bi6Var.c();
                if (rf5Var == null) {
                    if (str2 == null) {
                        str2 = on6.M0(2131742424, null);
                    }
                    d51.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    wf5.D(S.getContext(), bi6Var.b, rf5Var, null, S.getResourceProvider(), null, new uh6(bi6Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
