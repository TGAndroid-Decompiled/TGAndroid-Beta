package defpackage;

import android.os.Build;
import java.util.Locale;
public final class qf6 {
    public static final qf6 b = a(new Locale[0]);
    public final sf6 a;

    public qf6(sf6 sf6Var) {
        this.a = sf6Var;
    }

    public static qf6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new qf6(new tf6(ii0.e(localeArr)));
        }
        return new qf6(new rf6(localeArr));
    }

    public static qf6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = pf6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qf6) {
            if (this.a.equals(((qf6) obj).a)) {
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
