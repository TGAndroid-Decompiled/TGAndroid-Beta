package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class rk {
    public final String a;
    public final String b;
    public final String c;
    public final ew8 d;
    public final ArrayList e;

    public rk(String str, String str2, String str3, ew8 ew8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = ew8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rk) {
                rk rkVar = (rk) obj;
                if (this.a.equals(rkVar.a) && fx5.a(this.b, rkVar.b) && fx5.a(this.c, rkVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!fx5.a(str, str) || !this.d.equals(rkVar.d) || !this.e.equals(rkVar.e)) {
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
        int i = ku2.i(ku2.i(ku2.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + i) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
