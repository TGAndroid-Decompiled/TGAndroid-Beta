package defpackage;

import android.text.TextUtils;
public final class gwe {
    public final String a;
    public final String b;

    public gwe(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static boolean a(gwe gweVar, gwe gweVar2) {
        if (gweVar == gweVar2) {
            return true;
        }
        if (gweVar != null && gweVar2 != null) {
            return gweVar.equals(gweVar2);
        }
        return false;
    }

    public static gwe c(dtb dtbVar) {
        if (dtbVar instanceof etb) {
            return new gwe(((etb) dtbVar).emoticon, null);
        }
        if (!(dtbVar instanceof ftb)) {
            return null;
        }
        return new gwe(null, ((ftb) dtbVar).gift.slug);
    }

    public static gwe d(String str) {
        return new gwe(str, null);
    }

    public final boolean b() {
        if (TextUtils.isEmpty(this.a) && TextUtils.isEmpty(this.b)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        String replace;
        if (obj instanceof gwe) {
            gwe gweVar = (gwe) obj;
            String str = null;
            String str2 = this.a;
            if (str2 == null) {
                replace = null;
            } else {
                replace = str2.replace("️", "");
            }
            String str3 = gweVar.a;
            if (str3 != null) {
                str = str3.replace("️", "");
            }
            if (TextUtils.equals(replace, str) && TextUtils.equals(this.b, gweVar.b)) {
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
