package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
public final class k96 implements rjf {
    public final byte a;
    public final p96 b;
    public final String c;

    public k96(p96 p96Var, String str, byte b) {
        this.a = b;
        this.b = p96Var;
        this.c = str;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = this.c;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                ked kedVar = (ked) obj;
                jxb jxbVar = (jxb) obj2;
                p96Var.c();
                if (kedVar != null) {
                    p96Var.v(new PasskeysActivity(kedVar.passkeys), false);
                    if ("create".equalsIgnoreCase(str)) {
                        p96Var.y("addPasskeyRow");
                        return;
                    }
                    return;
                }
                return;
            default:
                w95 w95Var = (w95) obj;
                String str2 = (String) obj2;
                p96Var.c();
                if (w95Var == null) {
                    if (str2 == null) {
                        str2 = rf6.M0(2131742314, null);
                    }
                    j41.d0(str2);
                    return;
                }
                e T = LaunchActivity.T();
                if (T != null && T.getContext() != null) {
                    aa5.D(T.getContext(), p96Var.b, w95Var, null, T.getResourceProvider(), null, new j96(p96Var, str, (byte) 3));
                    return;
                }
                return;
        }
    }
}
