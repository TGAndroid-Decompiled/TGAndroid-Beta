package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class sk {
    public final String a;
    public final String b;
    public final String c;
    public final dx8 d;
    public final ArrayList e;

    public sk(String str, String str2, String str3, dx8 dx8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = dx8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sk) {
                sk skVar = (sk) obj;
                if (this.a.equals(skVar.a) && by5.a(this.b, skVar.b) && by5.a(this.c, skVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!by5.a(str, str) || !this.d.equals(skVar.d) || !this.e.equals(skVar.e)) {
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
        int h = zu2.h(zu2.h(zu2.h(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + h) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
