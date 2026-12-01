package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class dw6 {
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
    public final aw6 c;
    public final uv6 d;
    public final List e;
    public final String f;
    public final or5 g;
    public final long h;

    static {
        String str = ghc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public dw6(Uri uri, String str, aw6 aw6Var, uv6 uv6Var, List list, String str2, or5 or5Var, long j2) {
        this.a = uri;
        this.b = oj7.n(str);
        this.c = aw6Var;
        this.d = uv6Var;
        this.e = list;
        this.f = str2;
        this.g = or5Var;
        lr5 p2 = or5.p();
        for (int i2 = 0; i2 < or5Var.size(); i2++) {
            hw6 hw6Var = (hw6) or5Var.get(i2);
            ?? obj = new Object();
            obj.a = hw6Var.a;
            obj.b = hw6Var.b;
            obj.c = hw6Var.c;
            obj.d = hw6Var.d;
            obj.e = hw6Var.e;
            obj.f = hw6Var.f;
            obj.g = hw6Var.g;
            p2.c(new hw6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof dw6) {
                dw6 dw6Var = (dw6) obj;
                if (this.a.equals(dw6Var.a) && Objects.equals(this.b, dw6Var.b) && Objects.equals(this.c, dw6Var.c) && Objects.equals(this.d, dw6Var.d) && this.e.equals(dw6Var.e) && Objects.equals(this.f, dw6Var.f) && this.g.equals(dw6Var.g) && this.h == dw6Var.h) {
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
        aw6 aw6Var = this.c;
        if (aw6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = aw6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        uv6 uv6Var = this.d;
        if (uv6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = uv6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
