package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class tl {
    public final String a;
    public final String b;
    public final String c;
    public final s49 d;
    public final ArrayList e;

    public tl(String str, String str2, String str3, s49 s49Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = s49Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tl) {
                tl tlVar = (tl) obj;
                if (this.a.equals(tlVar.a) && n46.a(this.b, tlVar.b) && n46.a(this.c, tlVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!n46.a(str, str) || !this.d.equals(tlVar.d) || !this.e.equals(tlVar.e)) {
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
        int k = yw2.k(yw2.k(yw2.k(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + k) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
