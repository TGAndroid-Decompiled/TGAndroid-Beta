package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class m07 {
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
    public final jv5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final fv5 g;
    public final byte[] h;

    static {
        String str = lbf.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public m07(l07 l07Var) {
        boolean z;
        byte[] bArr;
        if (l07Var.f && l07Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        wyh.q(z);
        UUID uuid = l07Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = l07Var.b;
        this.c = l07Var.c;
        this.d = l07Var.d;
        this.f = l07Var.f;
        this.e = l07Var.e;
        this.g = l07Var.g;
        byte[] bArr2 = l07Var.h;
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
        if (!(obj instanceof m07)) {
            return false;
        }
        m07 m07Var = (m07) obj;
        if (this.a.equals(m07Var.a) && Objects.equals(this.b, m07Var.b) && Objects.equals(this.c, m07Var.c) && this.d == m07Var.d && this.f == m07Var.f && this.e == m07Var.e && this.g.equals(m07Var.g) && Arrays.equals(this.h, m07Var.h)) {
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
