package defpackage;

import android.text.TextUtils;
public final class fne {
    public final String a;
    public final String b;

    public fne(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(fne fneVar, fne fneVar2) {
        if (fneVar == fneVar2) {
            return true;
        }
        if (fneVar != null && fneVar2 != null) {
            return fneVar.equals(fneVar2);
        }
        return false;
    }

    public static fne c(czb czbVar) {
        if (czbVar instanceof dzb) {
            return new fne(((dzb) czbVar).emoticon, null);
        }
        if (!(czbVar instanceof ezb)) {
            return null;
        }
        return new fne(null, ((ezb) czbVar).gift.slug);
    }

    public static fne d(String str) {
        return new fne(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof fne) {
            fne fneVar = (fne) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = fneVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, fneVar.b)) {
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
