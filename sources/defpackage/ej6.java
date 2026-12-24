package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class ej6 implements dyc {
    public final byte a;
    public final kj6 b;
    public final String c;

    public ej6(kj6 kj6Var, String str, byte b) {
        this.a = b;
        this.b = kj6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                kj6Var.c();
                if (passkeys != null) {
                    kj6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        kj6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                ah5 ah5Var = (ah5) obj;
                String str2 = (String) obj2;
                kj6Var.c();
                if (ah5Var == null) {
                    if (str2 == null) {
                        str2 = xo6.M0(2131742348, null);
                    }
                    d61.c0(str2);
                    return;
                }
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    fh5.D(T.getContext(), kj6Var.b, ah5Var, null, T.getResourceProvider(), null, new dj6(kj6Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
