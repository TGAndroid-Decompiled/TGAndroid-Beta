package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class eu6 {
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
    public final bu6 c;
    public final vt6 d;
    public final List e;
    public final String f;
    public final op5 g;
    public final long h;

    static {
        String str = xec.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public eu6(Uri uri, String str, bu6 bu6Var, vt6 vt6Var, List list, String str2, op5 op5Var, long j2) {
        this.a = uri;
        this.b = lh7.n(str);
        this.c = bu6Var;
        this.d = vt6Var;
        this.e = list;
        this.f = str2;
        this.g = op5Var;
        lp5 p2 = op5.p();
        for (int i2 = 0; i2 < op5Var.size(); i2++) {
            iu6 iu6Var = (iu6) op5Var.get(i2);
            ?? obj = new Object();
            obj.a = iu6Var.a;
            obj.b = iu6Var.b;
            obj.c = iu6Var.c;
            obj.d = iu6Var.d;
            obj.e = iu6Var.e;
            obj.f = iu6Var.f;
            obj.g = iu6Var.g;
            p2.c(new iu6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof eu6) {
                eu6 eu6Var = (eu6) obj;
                if (this.a.equals(eu6Var.a) && Objects.equals(this.b, eu6Var.b) && Objects.equals(this.c, eu6Var.c) && Objects.equals(this.d, eu6Var.d) && this.e.equals(eu6Var.e) && Objects.equals(this.f, eu6Var.f) && this.g.equals(eu6Var.g) && this.h == eu6Var.h) {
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
        bu6 bu6Var = this.c;
        if (bu6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bu6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        vt6 vt6Var = this.d;
        if (vt6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = vt6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
