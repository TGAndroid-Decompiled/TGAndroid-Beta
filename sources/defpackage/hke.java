package defpackage;

import android.text.TextUtils;
public final class hke {
    public final String a;
    public final String b;

    public hke(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(hke hkeVar, hke hkeVar2) {
        if (hkeVar == hkeVar2) {
            return true;
        }
        if (hkeVar != null && hkeVar2 != null) {
            return hkeVar.equals(hkeVar2);
        }
        return false;
    }

    public static hke c(uwb uwbVar) {
        if (uwbVar instanceof vwb) {
            return new hke(((vwb) uwbVar).emoticon, null);
        }
        if (!(uwbVar instanceof wwb)) {
            return null;
        }
        return new hke(null, ((wwb) uwbVar).gift.slug);
    }

    public static hke d(String str) {
        return new hke(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof hke) {
            hke hkeVar = (hke) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = hkeVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, hkeVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.a;
        if (str != null) {
            i = str.replace("️", "").hashCode();
        } else {
            i = 0;
        }
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i ^ i2;
    }
}
