package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class mk {
    public final String a;
    public final String b;
    public final String c;
    public final iv8 d;
    public final ArrayList e;

    public mk(String str, String str2, String str3, iv8 iv8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = iv8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof mk) {
                mk mkVar = (mk) obj;
                if (this.a.equals(mkVar.a) && dw5.a(this.b, mkVar.b) && dw5.a(this.c, mkVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!dw5.a(str, str) || !this.d.equals(mkVar.d) || !this.e.equals(mkVar.e)) {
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
        int i = gu2.i(gu2.i(gu2.i(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + i) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
