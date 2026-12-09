package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class vh0 implements Runnable {
    public final byte a;
    public final si6 b;
    public final String c;

    public vh0(si6 si6Var, String str, byte b) {
        this.a = b;
        this.b = si6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                si6 si6Var = this.b;
                String str = this.c;
                si6Var.getClass();
                bm.f3(new vh0(si6Var, str, (byte) 1));
                return;
            default:
                si6 si6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                si6Var2.r = null;
                int i = si6Var2.s + 1;
                si6Var2.s = i;
                Locale locale3 = kh6.D0().y;
                if (si6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new md7(si6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new md7(si6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
