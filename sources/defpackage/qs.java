package defpackage;

import android.os.Build;
public final class qs {
    public final String a;
    public final sk b;

    public qs(String str, sk skVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = skVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qs) {
                qs qsVar = (qs) obj;
                if (hx5.a(this.a, qsVar.a)) {
                    String str = Build.MODEL;
                    if (hx5.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!hx5.a(str2, str2) || !this.b.equals(qsVar.b)) {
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
        int i = lu2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((wj6.LOG_ENVIRONMENT_PROD.hashCode() + i) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + wj6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
