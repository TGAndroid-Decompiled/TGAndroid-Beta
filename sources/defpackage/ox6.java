package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class ox6 {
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
    public final lx6 c;
    public final fx6 d;
    public final List e;
    public final String f;
    public final ys5 g;
    public final long h;

    static {
        String str = dkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ox6(Uri uri, String str, lx6 lx6Var, fx6 fx6Var, List list, String str2, ys5 ys5Var, long j2) {
        this.a = uri;
        this.b = al7.n(str);
        this.c = lx6Var;
        this.d = fx6Var;
        this.e = list;
        this.f = str2;
        this.g = ys5Var;
        vs5 p2 = ys5.p();
        for (int i2 = 0; i2 < ys5Var.size(); i2++) {
            sx6 sx6Var = (sx6) ys5Var.get(i2);
            ?? obj = new Object();
            obj.a = sx6Var.a;
            obj.b = sx6Var.b;
            obj.c = sx6Var.c;
            obj.d = sx6Var.d;
            obj.e = sx6Var.e;
            obj.f = sx6Var.f;
            obj.g = sx6Var.g;
            p2.c(new sx6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ox6) {
                ox6 ox6Var = (ox6) obj;
                if (this.a.equals(ox6Var.a) && Objects.equals(this.b, ox6Var.b) && Objects.equals(this.c, ox6Var.c) && Objects.equals(this.d, ox6Var.d) && this.e.equals(ox6Var.e) && Objects.equals(this.f, ox6Var.f) && this.g.equals(ox6Var.g) && this.h == ox6Var.h) {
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
        lx6 lx6Var = this.c;
        if (lx6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = lx6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        fx6 fx6Var = this.d;
        if (fx6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = fx6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
