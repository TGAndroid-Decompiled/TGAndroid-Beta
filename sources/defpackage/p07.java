package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class p07 {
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
    public final m07 c;
    public final g07 d;
    public final List e;
    public final String f;
    public final fv5 g;
    public final long h;

    static {
        String str = lbf.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public p07(Uri uri, String str, m07 m07Var, g07 g07Var, List list, String str2, fv5 fv5Var, long j2) {
        this.a = uri;
        this.b = xn7.n(str);
        this.c = m07Var;
        this.d = g07Var;
        this.e = list;
        this.f = str2;
        this.g = fv5Var;
        dv5 p2 = fv5.p();
        for (int i2 = 0; i2 < fv5Var.size(); i2++) {
            t07 t07Var = (t07) fv5Var.get(i2);
            ?? obj = new Object();
            obj.a = t07Var.a;
            obj.b = t07Var.b;
            obj.c = t07Var.c;
            obj.d = t07Var.d;
            obj.e = t07Var.e;
            obj.f = t07Var.f;
            obj.g = t07Var.g;
            p2.c(new t07(obj));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p07) {
                p07 p07Var = (p07) obj;
                if (this.a.equals(p07Var.a) && Objects.equals(this.b, p07Var.b) && Objects.equals(this.c, p07Var.c) && Objects.equals(this.d, p07Var.d) && this.e.equals(p07Var.e) && Objects.equals(this.f, p07Var.f) && this.g.equals(p07Var.g) && this.h == p07Var.h) {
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
        m07 m07Var = this.c;
        if (m07Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = m07Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        g07 g07Var = this.d;
        if (g07Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = g07Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
