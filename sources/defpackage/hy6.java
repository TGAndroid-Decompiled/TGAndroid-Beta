package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class hy6 {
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
    public final ey6 c;
    public final yx6 d;
    public final List e;
    public final String f;
    public final bu5 g;
    public final long h;

    static {
        String str = nkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public hy6(Uri uri, String str, ey6 ey6Var, yx6 yx6Var, List list, String str2, bu5 bu5Var, long j2) {
        this.a = uri;
        this.b = tl7.n(str);
        this.c = ey6Var;
        this.d = yx6Var;
        this.e = list;
        this.f = str2;
        this.g = bu5Var;
        yt5 p2 = bu5.p();
        for (int i2 = 0; i2 < bu5Var.size(); i2++) {
            ly6 ly6Var = (ly6) bu5Var.get(i2);
            ?? obj = new Object();
            obj.a = ly6Var.a;
            obj.b = ly6Var.b;
            obj.c = ly6Var.c;
            obj.d = ly6Var.d;
            obj.e = ly6Var.e;
            obj.f = ly6Var.f;
            obj.g = ly6Var.g;
            p2.c(new ly6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof hy6) {
                hy6 hy6Var = (hy6) obj;
                if (this.a.equals(hy6Var.a) && Objects.equals(this.b, hy6Var.b) && Objects.equals(this.c, hy6Var.c) && Objects.equals(this.d, hy6Var.d) && this.e.equals(hy6Var.e) && Objects.equals(this.f, hy6Var.f) && this.g.equals(hy6Var.g) && this.h == hy6Var.h) {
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
        ey6 ey6Var = this.c;
        if (ey6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ey6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        yx6 yx6Var = this.d;
        if (yx6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = yx6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
