package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class kh0 implements Runnable {
    public final byte a;
    public final wg6 b;
    public final String c;

    public kh0(wg6 wg6Var, String str, byte b) {
        this.a = b;
        this.b = wg6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                wg6 wg6Var = this.b;
                String str = this.c;
                wg6Var.getClass();
                ol.d3(new kh0(wg6Var, str, (byte) 1));
                return;
            default:
                wg6 wg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                wg6Var2.r = null;
                int i = wg6Var2.s + 1;
                wg6Var2.s = i;
                Locale locale3 = of6.D0().y;
                if (wg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new nb7(wg6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.c(new nb7(wg6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
