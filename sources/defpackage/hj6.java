package defpackage;

import android.os.Build;
import java.util.Locale;
public final class hj6 {
    public static final hj6 b = a(new Locale[0]);
    public final jj6 a;

    public hj6(jj6 jj6Var) {
        this.a = jj6Var;
    }

    public static hj6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new hj6(new kj6(kj0.e(localeArr)));
        }
        return new hj6(new ij6(localeArr));
    }

    public static hj6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = gj6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hj6) {
            if (this.a.equals(((hj6) obj).a)) {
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
