package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class n67 {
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
    public final k67 c;
    public final e67 d;
    public final List e;
    public final String f;
    public final b16 g;
    public final long h;

    static {
        String str = ayc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public n67(Uri uri, String str, k67 k67Var, e67 e67Var, List list, String str2, b16 b16Var, long j2) {
        this.a = uri;
        this.b = zt7.n(str);
        this.c = k67Var;
        this.d = e67Var;
        this.e = list;
        this.f = str2;
        this.g = b16Var;
        z06 p2 = b16.p();
        for (int i2 = 0; i2 < b16Var.size(); i2++) {
            r67 r67Var = (r67) b16Var.get(i2);
            ?? obj = new Object();
            obj.a = r67Var.a;
            obj.b = r67Var.b;
            obj.c = r67Var.c;
            obj.d = r67Var.d;
            obj.e = r67Var.e;
            obj.f = r67Var.f;
            obj.g = r67Var.g;
            p2.c(new r67(obj));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n67) {
                n67 n67Var = (n67) obj;
                if (this.a.equals(n67Var.a) && Objects.equals(this.b, n67Var.b) && Objects.equals(this.c, n67Var.c) && Objects.equals(this.d, n67Var.d) && this.e.equals(n67Var.e) && Objects.equals(this.f, n67Var.f) && this.g.equals(n67Var.g) && this.h == n67Var.h) {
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
        k67 k67Var = this.c;
        if (k67Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = k67Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        e67 e67Var = this.d;
        if (e67Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = e67Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
