package defpackage;

import android.os.Build;
import java.util.Locale;
public final class hi6 {
    public static final hi6 b = a(new Locale[0]);
    public final ji6 a;

    public hi6(ji6 ji6Var) {
        this.a = ji6Var;
    }

    public static hi6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new hi6(new ki6(ui0.e(localeArr)));
        }
        return new hi6(new ii6(localeArr));
    }

    public static hi6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = gi6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hi6) {
            if (this.a.equals(((hi6) obj).a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
