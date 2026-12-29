package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class mi0 implements Runnable {
    public final byte a;
    public final nk6 b;
    public final String c;

    public mi0(nk6 nk6Var, String str, byte b) {
        this.a = b;
        this.b = nk6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                nk6 nk6Var = this.b;
                String str = this.c;
                nk6Var.getClass();
                nm.h3(new mi0(nk6Var, str, (byte) 1));
                return;
            default:
                nk6 nk6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                nk6Var2.r = null;
                int i = nk6Var2.s + 1;
                nk6Var2.s = i;
                Locale locale3 = fj6.D0().y;
                if (nk6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new xe7(nk6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new xe7(nk6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
