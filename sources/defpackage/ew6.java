package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class ew6 {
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
    public final bw6 c;
    public final vv6 d;
    public final List e;
    public final String f;
    public final pr5 g;
    public final long h;

    static {
        String str = jhc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ew6(Uri uri, String str, bw6 bw6Var, vv6 vv6Var, List list, String str2, pr5 pr5Var, long j2) {
        this.a = uri;
        this.b = pj7.n(str);
        this.c = bw6Var;
        this.d = vv6Var;
        this.e = list;
        this.f = str2;
        this.g = pr5Var;
        mr5 p2 = pr5.p();
        for (int i2 = 0; i2 < pr5Var.size(); i2++) {
            iw6 iw6Var = (iw6) pr5Var.get(i2);
            ?? obj = new Object();
            obj.a = iw6Var.a;
            obj.b = iw6Var.b;
            obj.c = iw6Var.c;
            obj.d = iw6Var.d;
            obj.e = iw6Var.e;
            obj.f = iw6Var.f;
            obj.g = iw6Var.g;
            p2.c(new iw6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ew6) {
                ew6 ew6Var = (ew6) obj;
                if (this.a.equals(ew6Var.a) && Objects.equals(this.b, ew6Var.b) && Objects.equals(this.c, ew6Var.c) && Objects.equals(this.d, ew6Var.d) && this.e.equals(ew6Var.e) && Objects.equals(this.f, ew6Var.f) && this.g.equals(ew6Var.g) && this.h == ew6Var.h) {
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
        bw6 bw6Var = this.c;
        if (bw6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bw6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        vv6 vv6Var = this.d;
        if (vv6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = vv6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
