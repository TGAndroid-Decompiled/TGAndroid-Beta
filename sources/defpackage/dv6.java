package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class dv6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final wq5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final sq5 g;
    public final byte[] h;

    static {
        String str = egc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public dv6(cv6 cv6Var) {
        boolean z;
        byte[] bArr;
        if (cv6Var.f && cv6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        u0f.p(z);
        UUID uuid = cv6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = cv6Var.b;
        this.c = cv6Var.c;
        this.d = cv6Var.d;
        this.f = cv6Var.f;
        this.e = cv6Var.e;
        this.g = cv6Var.g;
        byte[] bArr2 = cv6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        } else {
            bArr = null;
        }
        this.h = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dv6)) {
            return false;
        }
        dv6 dv6Var = (dv6) obj;
        if (this.a.equals(dv6Var.a) && Objects.equals(this.b, dv6Var.b) && Objects.equals(this.c, dv6Var.c) && this.d == dv6Var.d && this.f == dv6Var.f && this.e == dv6Var.e && this.g.equals(dv6Var.g) && Arrays.equals(this.h, dv6Var.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        if (uri != null) {
            i2 = uri.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.g.hashCode();
        return Arrays.hashCode(this.h) + ((hashCode3 + ((((((((hashCode2 + ((hashCode + i2) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
