package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class ga6 implements yjc {
    public final byte a;
    public final na6 b;
    public final String c;

    public ga6(na6 na6Var, String str, byte b) {
        this.a = b;
        this.b = na6Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                na6Var.c();
                if (passkeys != null) {
                    na6Var.u(new PasskeysActivity(passkeys.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        na6Var.x("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                w85 w85Var = (w85) obj;
                String str2 = (String) obj2;
                na6Var.c();
                if (w85Var == null) {
                    if (str2 == null) {
                        str2 = ag6.M0(2131742504, null);
                    }
                    c41.c0(str2);
                    return;
                }
                e S = LaunchActivity.S();
                if (S != null && S.getContext() != null) {
                    b95.D(S.getContext(), na6Var.b, w85Var, null, S.getResourceProvider(), null, new fa6(na6Var, str, (byte) 1));
                    return;
                }
                return;
        }
    }
}
