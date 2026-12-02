package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class kh0 implements Runnable {
    public final byte a;
    public final xg6 b;
    public final String c;

    public kh0(xg6 xg6Var, String str, byte b) {
        this.a = b;
        this.b = xg6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                xg6 xg6Var = this.b;
                String str = this.c;
                xg6Var.getClass();
                ol.d3(new kh0(xg6Var, str, (byte) 1));
                return;
            default:
                xg6 xg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                xg6Var2.r = null;
                int i = xg6Var2.s + 1;
                xg6Var2.s = i;
                Locale locale3 = pf6.D0().y;
                if (xg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new ob7(xg6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.c(new ob7(xg6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
