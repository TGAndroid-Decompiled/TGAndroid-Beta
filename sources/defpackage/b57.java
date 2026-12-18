package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class b57 {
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
    public final y47 c;
    public final s47 d;
    public final List e;
    public final String f;
    public final uz5 g;
    public final long h;

    static {
        String str = ovc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public b57(Uri uri, String str, y47 y47Var, s47 s47Var, List list, String str2, uz5 uz5Var, long j2) {
        this.a = uri;
        this.b = ns7.n(str);
        this.c = y47Var;
        this.d = s47Var;
        this.e = list;
        this.f = str2;
        this.g = uz5Var;
        sz5 p2 = uz5.p();
        for (int i2 = 0; i2 < uz5Var.size(); i2++) {
            f57 f57Var = (f57) uz5Var.get(i2);
            ?? obj = new Object();
            obj.a = f57Var.a;
            obj.b = f57Var.b;
            obj.c = f57Var.c;
            obj.d = f57Var.d;
            obj.e = f57Var.e;
            obj.f = f57Var.f;
            obj.g = f57Var.g;
            p2.c(new f57(obj));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b57) {
                b57 b57Var = (b57) obj;
                if (this.a.equals(b57Var.a) && Objects.equals(this.b, b57Var.b) && Objects.equals(this.c, b57Var.c) && Objects.equals(this.d, b57Var.d) && this.e.equals(b57Var.e) && Objects.equals(this.f, b57Var.f) && this.g.equals(b57Var.g) && this.h == b57Var.h) {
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
        y47 y47Var = this.c;
        if (y47Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = y47Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        s47 s47Var = this.d;
        if (s47Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = s47Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
