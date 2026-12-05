package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class lh0 implements Runnable {
    public final byte a;
    public final ih6 b;
    public final String c;

    public lh0(ih6 ih6Var, String str, byte b) {
        this.a = b;
        this.b = ih6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                ih6 ih6Var = this.b;
                String str = this.c;
                ih6Var.getClass();
                pl.e3(new lh0(ih6Var, str, (byte) 1));
                return;
            default:
                ih6 ih6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ih6Var2.r = null;
                int i = ih6Var2.s + 1;
                ih6Var2.s = i;
                Locale locale3 = ag6.D0().y;
                if (ih6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new zb7(ih6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new zb7(ih6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
