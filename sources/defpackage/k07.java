package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class k07 {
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
    public final h07 c;
    public final b07 d;
    public final List e;
    public final String f;
    public final lv5 g;
    public final long h;

    static {
        String str = spc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public k07(Uri uri, String str, h07 h07Var, b07 b07Var, List list, String str2, lv5 lv5Var, long j2) {
        this.a = uri;
        this.b = yn7.n(str);
        this.c = h07Var;
        this.d = b07Var;
        this.e = list;
        this.f = str2;
        this.g = lv5Var;
        iv5 p2 = lv5.p();
        for (int i2 = 0; i2 < lv5Var.size(); i2++) {
            o07 o07Var = (o07) lv5Var.get(i2);
            ?? obj = new Object();
            obj.a = o07Var.a;
            obj.b = o07Var.b;
            obj.c = o07Var.c;
            obj.d = o07Var.d;
            obj.e = o07Var.e;
            obj.f = o07Var.f;
            obj.g = o07Var.g;
            p2.c(new o07(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof k07) {
                k07 k07Var = (k07) obj;
                if (this.a.equals(k07Var.a) && Objects.equals(this.b, k07Var.b) && Objects.equals(this.c, k07Var.c) && Objects.equals(this.d, k07Var.d) && this.e.equals(k07Var.e) && Objects.equals(this.f, k07Var.f) && this.g.equals(k07Var.g) && this.h == k07Var.h) {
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
        h07 h07Var = this.c;
        if (h07Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = h07Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        b07 b07Var = this.d;
        if (b07Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = b07Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
