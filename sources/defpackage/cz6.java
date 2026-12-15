package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class cz6 {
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
    public final zy6 c;
    public final ty6 d;
    public final List e;
    public final String f;
    public final wu5 g;
    public final long h;

    static {
        String str = gmc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public cz6(Uri uri, String str, zy6 zy6Var, ty6 ty6Var, List list, String str2, wu5 wu5Var, long j2) {
        this.a = uri;
        this.b = qm7.n(str);
        this.c = zy6Var;
        this.d = ty6Var;
        this.e = list;
        this.f = str2;
        this.g = wu5Var;
        tu5 p2 = wu5.p();
        for (int i2 = 0; i2 < wu5Var.size(); i2++) {
            gz6 gz6Var = (gz6) wu5Var.get(i2);
            ?? obj = new Object();
            obj.a = gz6Var.a;
            obj.b = gz6Var.b;
            obj.c = gz6Var.c;
            obj.d = gz6Var.d;
            obj.e = gz6Var.e;
            obj.f = gz6Var.f;
            obj.g = gz6Var.g;
            p2.c(new gz6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cz6) {
                cz6 cz6Var = (cz6) obj;
                if (this.a.equals(cz6Var.a) && Objects.equals(this.b, cz6Var.b) && Objects.equals(this.c, cz6Var.c) && Objects.equals(this.d, cz6Var.d) && this.e.equals(cz6Var.e) && Objects.equals(this.f, cz6Var.f) && this.g.equals(cz6Var.g) && this.h == cz6Var.h) {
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
        zy6 zy6Var = this.c;
        if (zy6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = zy6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        ty6 ty6Var = this.d;
        if (ty6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = ty6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
