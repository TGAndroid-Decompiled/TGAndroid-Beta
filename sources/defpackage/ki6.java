package defpackage;

import android.os.Build;
import java.util.Locale;
public final class ki6 {
    public static final ki6 b = a(new Locale[0]);
    public final mi6 a;

    public ki6(mi6 mi6Var) {
        this.a = mi6Var;
    }

    public static ki6 a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new ki6(new ni6(ui0.e(localeArr)));
        }
        return new ki6(new li6(localeArr));
    }

    public static ki6 b(String str) {
        if (str != null && !str.isEmpty()) {
            String[] split = str.split(",", -1);
            int length = split.length;
            Locale[] localeArr = new Locale[length];
            for (int i = 0; i < length; i++) {
                String str2 = split[i];
                int i2 = ji6.a;
                localeArr[i] = Locale.forLanguageTag(str2);
            }
            return a(localeArr);
        }
        return b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ki6) {
            if (this.a.equals(((ki6) obj).a)) {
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
