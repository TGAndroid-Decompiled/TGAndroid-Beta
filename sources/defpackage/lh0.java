package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class lh0 implements Runnable {
    public final byte a;
    public final yg6 b;
    public final String c;

    public lh0(yg6 yg6Var, String str, byte b) {
        this.a = b;
        this.b = yg6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                yg6 yg6Var = this.b;
                String str = this.c;
                yg6Var.getClass();
                pl.e3(new lh0(yg6Var, str, (byte) 1));
                return;
            default:
                yg6 yg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                yg6Var2.r = null;
                int i = yg6Var2.s + 1;
                yg6Var2.s = i;
                Locale locale3 = qf6.D0().y;
                if (yg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ob7(yg6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new ob7(yg6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
