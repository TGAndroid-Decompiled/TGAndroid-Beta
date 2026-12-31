package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class gl {
    public final String a;
    public final String b;
    public final String c;
    public final pt8 d;
    public final ArrayList e;

    public gl(String str, String str2, String str3, pt8 pt8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = pt8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gl) {
                gl glVar = (gl) obj;
                if (this.a.equals(glVar.a) && lv5.a(this.b, glVar.b) && lv5.a(this.c, glVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!lv5.a(str, str) || !this.d.equals(glVar.d) || !this.e.equals(glVar.e)) {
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
        int k = os2.k(os2.k(os2.k(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + k) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
