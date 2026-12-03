package defpackage;

import android.os.Build;
import java.util.ArrayList;
public final class fk {
    public final String a;
    public final String b;
    public final String c;
    public final tt8 d;
    public final ArrayList e;

    public fk(String str, String str2, String str3, tt8 tt8Var, ArrayList arrayList) {
        String str4 = Build.MANUFACTURER;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = tt8Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fk) {
                fk fkVar = (fk) obj;
                if (this.a.equals(fkVar.a) && ov5.a(this.b, fkVar.b) && ov5.a(this.c, fkVar.c)) {
                    String str = Build.MANUFACTURER;
                    if (!ov5.a(str, str) || !this.d.equals(fkVar.d) || !this.e.equals(fkVar.e)) {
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
        int j = wt2.j(wt2.j(wt2.j(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, Build.MANUFACTURER);
        return this.e.hashCode() + ((this.d.hashCode() + j) * 31);
    }

    public final String toString() {
        return "AndroidApplicationInfo(packageName=" + this.a + ", versionName=" + this.b + ", appBuildVersion=" + this.c + ", deviceManufacturer=" + Build.MANUFACTURER + ", currentProcessDetails=" + this.d + ", appProcessDetails=" + this.e + ')';
    }
}
