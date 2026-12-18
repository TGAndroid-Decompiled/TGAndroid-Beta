package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class ii0 implements Runnable {
    public final byte a;
    public final xo6 b;
    public final String c;

    public ii0(xo6 xo6Var, String str, byte b) {
        this.a = b;
        this.b = xo6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                xo6 xo6Var = this.b;
                String str = this.c;
                xo6Var.getClass();
                cm.f3(new ii0(xo6Var, str, (byte) 1));
                return;
            default:
                xo6 xo6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                xo6Var2.r = null;
                int i = xo6Var2.s + 1;
                xo6Var2.s = i;
                Locale locale3 = on6.D0().y;
                if (xo6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new tj7(xo6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new tj7(xo6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
