package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class ij0 implements Runnable {
    public final byte a;
    public final dq6 b;
    public final String c;

    public ij0(dq6 dq6Var, String str, byte b) {
        this.a = b;
        this.b = dq6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                dq6 dq6Var = this.b;
                String str = this.c;
                dq6Var.getClass();
                cn.g3(new ij0(dq6Var, str, (byte) 1));
                return;
            default:
                dq6 dq6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                dq6Var2.r = null;
                int i = dq6Var2.s + 1;
                dq6Var2.s = i;
                Locale locale3 = uo6.D0().y;
                if (dq6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new pk7(dq6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new pk7(dq6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
