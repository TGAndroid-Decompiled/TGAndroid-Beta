package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class mg0 implements Runnable {
    public final byte a;
    public final ff6 b;
    public final String c;

    public mg0(ff6 ff6Var, String str, byte b) {
        this.a = b;
        this.b = ff6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                ff6 ff6Var = this.b;
                String str = this.c;
                ff6Var.getClass();
                hl.d3(new mg0(ff6Var, str, (byte) 1));
                return;
            default:
                ff6 ff6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ff6Var2.r = null;
                int i = ff6Var2.s + 1;
                ff6Var2.s = i;
                Locale locale3 = xd6.D0().y;
                if (ff6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new u97(ff6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.c(new u97(ff6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
