package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class fj0 implements Runnable {
    public final byte a;
    public final zp6 b;
    public final String c;

    public fj0(zp6 zp6Var, String str, byte b) {
        this.a = b;
        this.b = zp6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                zp6 zp6Var = this.b;
                String str = this.c;
                zp6Var.getClass();
                an.h3(new fj0(zp6Var, str, (byte) 1));
                return;
            default:
                zp6 zp6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                zp6Var2.r = null;
                int i = zp6Var2.s + 1;
                zp6Var2.s = i;
                Locale locale3 = qo6.D0().y;
                if (zp6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new tk7(zp6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new tk7(zp6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
