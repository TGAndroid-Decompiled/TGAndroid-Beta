package defpackage;

import android.os.Build;
public final class fs {
    public final String a;
    public final gk b;

    public fs(String str, gk gkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = gkVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fs) {
                fs fsVar = (fs) obj;
                if (qv5.a(this.a, fsVar.a)) {
                    String str = Build.MODEL;
                    if (qv5.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!qv5.a(str2, str2) || !this.b.equals(fsVar.b)) {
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
        int i = zt2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((ci6.LOG_ENVIRONMENT_PROD.hashCode() + i) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ci6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
