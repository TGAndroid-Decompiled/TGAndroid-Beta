package defpackage;

import android.os.Build;
public final class tt {
    public final String a;
    public final tl b;

    public tt(String str, tl tlVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = tlVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tt) {
                tt ttVar = (tt) obj;
                if (n46.a(this.a, ttVar.a)) {
                    String str = Build.MODEL;
                    if (n46.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!n46.a(str2, str2) || !this.b.equals(ttVar.b)) {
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
        int k = yw2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((hr6.LOG_ENVIRONMENT_PROD.hashCode() + k) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + hr6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
