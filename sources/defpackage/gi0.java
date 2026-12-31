package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class gi0 implements Runnable {
    public final byte a;
    public final u42 b;
    public final String c;

    public gi0(u42 u42Var, String str, byte b) {
        this.a = b;
        this.b = u42Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                u42 u42Var = this.b;
                String str = this.c;
                u42Var.getClass();
                pm.h3(new gi0(u42Var, str, (byte) 1));
                return;
            default:
                u42 u42Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                u42Var2.r = null;
                int i = u42Var2.s + 1;
                u42Var2.s = i;
                Locale locale3 = rf6.D0().y;
                if (u42Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ua7(u42Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new ua7(u42Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
