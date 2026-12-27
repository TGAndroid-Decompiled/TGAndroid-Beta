package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class g67 {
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
    public final d67 c;
    public final x57 d;
    public final List e;
    public final String f;
    public final t06 g;
    public final long h;

    static {
        String str = ghe.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public g67(Uri uri, String str, d67 d67Var, x57 x57Var, List list, String str2, t06 t06Var, long j2) {
        this.a = uri;
        this.b = vt7.n(str);
        this.c = d67Var;
        this.d = x57Var;
        this.e = list;
        this.f = str2;
        this.g = t06Var;
        r06 p2 = t06.p();
        for (int i2 = 0; i2 < t06Var.size(); i2++) {
            k67 k67Var = (k67) t06Var.get(i2);
            ?? obj = new Object();
            obj.a = k67Var.a;
            obj.b = k67Var.b;
            obj.c = k67Var.c;
            obj.d = k67Var.d;
            obj.e = k67Var.e;
            obj.f = k67Var.f;
            obj.g = k67Var.g;
            p2.c(new k67(obj));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g67) {
                g67 g67Var = (g67) obj;
                if (this.a.equals(g67Var.a) && Objects.equals(this.b, g67Var.b) && Objects.equals(this.c, g67Var.c) && Objects.equals(this.d, g67Var.d) && this.e.equals(g67Var.e) && Objects.equals(this.f, g67Var.f) && this.g.equals(g67Var.g) && this.h == g67Var.h) {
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
        d67 d67Var = this.c;
        if (d67Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = d67Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        x57 x57Var = this.d;
        if (x57Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = x57Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
