package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class iz6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final fz6 c;
    public final zy6 d;
    public final List e;
    public final String f;
    public final dv5 g;
    public final long h;

    static {
        String str = t7f.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public iz6(Uri uri, String str, fz6 fz6Var, zy6 zy6Var, List list, String str2, dv5 dv5Var, long j2) {
        this.a = uri;
        this.b = sm7.n(str);
        this.c = fz6Var;
        this.d = zy6Var;
        this.e = list;
        this.f = str2;
        this.g = dv5Var;
        bv5 p2 = dv5.p();
        for (int i2 = 0; i2 < dv5Var.size(); i2++) {
            mz6 mz6Var = (mz6) dv5Var.get(i2);
            ?? obj = new Object();
            obj.a = mz6Var.a;
            obj.b = mz6Var.b;
            obj.c = mz6Var.c;
            obj.d = mz6Var.d;
            obj.e = mz6Var.e;
            obj.f = mz6Var.f;
            obj.g = mz6Var.g;
            p2.c(new mz6(obj));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof iz6) {
                iz6 iz6Var = (iz6) obj;
                if (this.a.equals(iz6Var.a) && Objects.equals(this.b, iz6Var.b) && Objects.equals(this.c, iz6Var.c) && Objects.equals(this.d, iz6Var.d) && this.e.equals(iz6Var.e) && Objects.equals(this.f, iz6Var.f) && this.g.equals(iz6Var.g) && this.h == iz6Var.h) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.a.hashCode() * 31;
        int i2 = 0;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i3 = (hashCode4 + hashCode) * 31;
        fz6 fz6Var = this.c;
        if (fz6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fz6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        zy6 zy6Var = this.d;
        if (zy6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = zy6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
