package defpackage;

import android.os.Build;
import java.util.Locale;
public final class so6 {
    public static final so6 b = a(new Locale[0]);
    public final uo6 a;

    public so6(uo6 uo6Var) {
        this.a = uo6Var;
    }

    public static so6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new so6(new vo6(dk0.e(localeArr)));
        }
        return new so6(new to6(localeArr));
    }

    public static so6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = ro6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof so6) {
            if (this.a.equals(((so6) obj).a)) {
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
