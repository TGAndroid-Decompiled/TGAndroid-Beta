package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class sw6 {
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
    public final pw6 c;
    public final jw6 d;
    public final List e;
    public final String f;
    public final vr5 g;
    public final long h;

    static {
        String str = pjf.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public sw6(Uri uri, String str, pw6 pw6Var, jw6 jw6Var, List list, String str2, vr5 vr5Var, long j2) {
        this.a = uri;
        this.b = rj7.n(str);
        this.c = pw6Var;
        this.d = jw6Var;
        this.e = list;
        this.f = str2;
        this.g = vr5Var;
        tr5 p2 = vr5.p();
        for (int i2 = 0; i2 < vr5Var.size(); i2++) {
            vw6 vw6Var = (vw6) vr5Var.get(i2);
            ?? obj = new Object();
            obj.d = vw6Var.a;
            obj.a = vw6Var.b;
            obj.e = vw6Var.c;
            obj.b = vw6Var.d;
            obj.c = vw6Var.e;
            obj.f = vw6Var.f;
            obj.g = vw6Var.g;
            p2.c(new vw6(obj));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sw6) {
                sw6 sw6Var = (sw6) obj;
                if (this.a.equals(sw6Var.a) && Objects.equals(this.b, sw6Var.b) && Objects.equals(this.c, sw6Var.c) && Objects.equals(this.d, sw6Var.d) && this.e.equals(sw6Var.e) && Objects.equals(this.f, sw6Var.f) && this.g.equals(sw6Var.g) && this.h == sw6Var.h) {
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
        pw6 pw6Var = this.c;
        if (pw6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = pw6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        jw6 jw6Var = this.d;
        if (jw6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = jw6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
