package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class nh0 implements Runnable {
    public final byte a;
    public final ve6 b;
    public final String c;

    public nh0(ve6 ve6Var, String str, byte b) {
        this.a = b;
        this.b = ve6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                ve6 ve6Var = this.b;
                String str = this.c;
                ve6Var.getClass();
                hm.c3(new nh0(ve6Var, str, (byte) 1));
                return;
            default:
                ve6 ve6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ve6Var2.r = null;
                int i = ve6Var2.s + 1;
                ve6Var2.s = i;
                Locale locale3 = nd6.D0().y;
                if (ve6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new o97(ve6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.c(new o97(ve6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
