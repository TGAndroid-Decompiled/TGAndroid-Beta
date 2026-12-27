package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class rl {
    public final String a;
    public final String b;
    public final String c;
    public final m59 d;
    public final ArrayList e;

    public rl(String str, String str2, String str3, m59 m59Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = m59Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rl) {
                rl rlVar = (rl) obj;
                if (this.a.equals(rlVar.a) && i46.a(this.b, rlVar.b) && i46.a(this.c, rlVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!i46.a(str, str) || !this.d.equals(rlVar.d) || !this.e.equals(rlVar.e)) {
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
        int k = sw2.k(sw2.k(sw2.k(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + k) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
