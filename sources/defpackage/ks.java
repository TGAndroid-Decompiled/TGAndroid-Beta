package defpackage;

import android.os.Build;
public final class ks {
    public final String a;
    public final mk b;

    public ks(String str, mk mkVar) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = mkVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ks) {
                ks ksVar = (ks) obj;
                if (dw5.a(this.a, ksVar.a)) {
                    String str = Build.MODEL;
                    if (dw5.a(str, str)) {
                        String str2 = Build.VERSION.RELEASE;
                        if (!dw5.a(str2, str2) || !this.b.equals(ksVar.b)) {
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
        int i = gu2.i((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 48517567) * 31, 31, Build.VERSION.RELEASE);
        return this.b.hashCode() + ((ri6.LOG_ENVIRONMENT_PROD.hashCode() + i) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=3.0.8, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + ri6.LOG_ENVIRONMENT_PROD + ", androidAppInfo=" + this.b + ')';
    }
}
