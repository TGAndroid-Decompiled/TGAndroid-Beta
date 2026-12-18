package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class tk {
    public final String a;
    public final String b;
    public final String c;
    public final c49 d;
    public final ArrayList e;

    public tk(String str, String str2, String str3, c49 c49Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = c49Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tk) {
                tk tkVar = (tk) obj;
                if (this.a.equals(tkVar.a) && j36.a(this.b, tkVar.b) && j36.a(this.c, tkVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!j36.a(str, str) || !this.d.equals(tkVar.d) || !this.e.equals(tkVar.e)) {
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
        int k = xv2.k(xv2.k(xv2.k(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + k) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
