package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class dd6 implements vpc {
    public final byte a;
    public final jd6 b;
    public final String c;

    public dd6(jd6 jd6Var, String str, byte b) {
        this.a = b;
        this.b = jd6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        jd6 jd6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                jd6Var.c();
                if (passkeys != null) {
                    jd6Var.v(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        jd6Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                kb5 kb5Var = (kb5) obj;
                String str2 = (String) obj2;
                jd6Var.c();
                if (kb5Var == null) {
                    if (str2 == null) {
                        str2 = wi6.M0(2131742379, null);
                    }
                    j41.c0(str2);
                    return;
                }
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    pb5.D(T.getContext(), jd6Var.b, kb5Var, null, T.getResourceProvider(), null, new cd6(jd6Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
