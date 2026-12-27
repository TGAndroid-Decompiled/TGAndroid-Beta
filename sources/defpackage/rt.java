package defpackage;

import android.os.Build;
public final class rt {
    public final String a;
    public final rl b;

    public rt(String str, rl rlVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = rlVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rt) {
                rt rtVar = (rt) obj;
                if (i46.a(this.a, rtVar.a)) {
                    String str = Build.MODEL;
                    if (i46.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!i46.a(str2, str2) || !this.b.equals(rtVar.b)) {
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
        int k = sw2.k((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((dr6.LOG_ENVIRONMENT_PROD.hashCode() + k) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + dr6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
