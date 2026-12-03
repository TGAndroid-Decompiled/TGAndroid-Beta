package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class gk {
    public final String a;
    public final String b;
    public final String c;
    public final ut8 d;
    public final ArrayList e;

    public gk(String str, String str2, String str3, ut8 ut8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ut8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gk) {
                gk gkVar = (gk) obj;
                if (this.a.equals(gkVar.a) && qv5.a(this.b, gkVar.b) && qv5.a(this.c, gkVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!qv5.a(str, str) || !this.d.equals(gkVar.d) || !this.e.equals(gkVar.e)) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = zt2.i(zt2.i(zt2.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + i) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
