package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class ix6 {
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
    public final fx6 c;
    public final zw6 d;
    public final List e;
    public final String f;
    public final rs5 g;
    public final long h;

    static {
        String str = wjc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ix6(Uri uri, String str, fx6 fx6Var, zw6 zw6Var, List list, String str2, rs5 rs5Var, long j2) {
        this.a = uri;
        this.b = uk7.n(str);
        this.c = fx6Var;
        this.d = zw6Var;
        this.e = list;
        this.f = str2;
        this.g = rs5Var;
        os5 p2 = rs5.p();
        for (int i2 = 0; i2 < rs5Var.size(); i2++) {
            mx6 mx6Var = (mx6) rs5Var.get(i2);
            ?? obj = new Object();
            obj.a = mx6Var.a;
            obj.b = mx6Var.b;
            obj.c = mx6Var.c;
            obj.d = mx6Var.d;
            obj.e = mx6Var.e;
            obj.f = mx6Var.f;
            obj.g = mx6Var.g;
            p2.c(new mx6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ix6) {
                ix6 ix6Var = (ix6) obj;
                if (this.a.equals(ix6Var.a) && Objects.equals(this.b, ix6Var.b) && Objects.equals(this.c, ix6Var.c) && Objects.equals(this.d, ix6Var.d) && this.e.equals(ix6Var.e) && Objects.equals(this.f, ix6Var.f) && this.g.equals(ix6Var.g) && this.h == ix6Var.h) {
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
        fx6 fx6Var = this.c;
        if (fx6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = fx6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        zw6 zw6Var = this.d;
        if (zw6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = zw6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
