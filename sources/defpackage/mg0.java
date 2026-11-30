package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class mg0 implements Runnable {
    public final byte a;
    public final ae6 b;
    public final String c;

    public mg0(ae6 ae6Var, String str, byte b) {
        this.a = b;
        this.b = ae6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                ae6 ae6Var = this.b;
                String str = this.c;
                ae6Var.getClass();
                gl.d3(new mg0(ae6Var, str, (byte) 1));
                return;
            default:
                ae6 ae6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ae6Var2.r = null;
                int i = ae6Var2.s + 1;
                ae6Var2.s = i;
                Locale locale3 = sc6.D0().y;
                if (ae6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new s87(ae6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.c(new s87(ae6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
