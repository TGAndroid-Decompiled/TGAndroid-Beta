package defpackage;

import android.os.Build;
import java.util.Locale;
public final class ji6 {
    public static final ji6 b = a(new Locale[0]);
    public final li6 a;

    public ji6(li6 li6Var) {
        this.a = li6Var;
    }

    public static ji6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new ji6(new mi6(ui0.e(localeArr)));
        }
        return new ji6(new ki6(localeArr));
    }

    public static ji6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = ii6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ji6) {
            if (this.a.equals(((ji6) obj).a)) {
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
