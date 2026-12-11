package defpackage;

import android.os.Build;
public final class qs {
    public final String a;
    public final rk b;

    public qs(String str, rk rkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = rkVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof qs) {
                qs qsVar = (qs) obj;
                if (fx5.a(this.a, qsVar.a)) {
                    String str = Build.MODEL;
                    if (fx5.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!fx5.a(str2, str2) || !this.b.equals(qsVar.b)) {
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
        int i = ku2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((vj6.LOG_ENVIRONMENT_PROD.hashCode() + i) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + vj6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
