package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class sk {
    public final String a;
    public final String b;
    public final String c;
    public final nw8 d;
    public final ArrayList e;

    public sk(String str, String str2, String str3, nw8 nw8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = nw8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sk) {
                sk skVar = (sk) obj;
                if (this.a.equals(skVar.a) && hx5.a(this.b, skVar.b) && hx5.a(this.c, skVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!hx5.a(str, str) || !this.d.equals(skVar.d) || !this.e.equals(skVar.e)) {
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
        int i = lu2.i(lu2.i(lu2.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + i) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
