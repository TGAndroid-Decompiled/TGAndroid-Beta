package defpackage;

import android.os.Build;
public final class ft {
    public final String a;
    public final gl b;

    public ft(String str, gl glVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = glVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ft) {
                ft ftVar = (ft) obj;
                if (lv5.a(this.a, ftVar.a)) {
                    String str = Build.MODEL;
                    if (lv5.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!lv5.a(str2, str2) || !this.b.equals(ftVar.b)) {
                            return false;
                        }
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int k = os2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((ai6.LOG_ENVIRONMENT_PROD.hashCode() + k) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ai6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
