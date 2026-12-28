package defpackage;

import android.os.Build;
public final class dt {
    public final String a;
    public final el b;

    public dt(String str, el elVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = elVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dt) {
                dt dtVar = (dt) obj;
                if (uy5.a(this.a, dtVar.a)) {
                    String str = Build.MODEL;
                    if (uy5.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!uy5.a(str2, str2) || !this.b.equals(dtVar.b)) {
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
        int k = du2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((wk6.LOG_ENVIRONMENT_PROD.hashCode() + k) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + wk6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
