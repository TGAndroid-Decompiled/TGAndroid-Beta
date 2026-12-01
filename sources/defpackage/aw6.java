package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class aw6 {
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
    public final sr5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final or5 g;
    public final byte[] h;

    static {
        String str = ghc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public aw6(zv6 zv6Var) {
        boolean z;
        byte[] bArr;
        if (zv6Var.f && zv6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        u1f.p(z);
        UUID uuid = zv6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = zv6Var.b;
        this.c = zv6Var.c;
        this.d = zv6Var.d;
        this.f = zv6Var.f;
        this.e = zv6Var.e;
        this.g = zv6Var.g;
        byte[] bArr2 = zv6Var.h;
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
        if (!(obj instanceof aw6)) {
            return false;
        }
        aw6 aw6Var = (aw6) obj;
        if (this.a.equals(aw6Var.a) && Objects.equals(this.b, aw6Var.b) && Objects.equals(this.c, aw6Var.c) && this.d == aw6Var.d && this.f == aw6Var.f && this.e == aw6Var.e && this.g.equals(aw6Var.g) && Arrays.equals(this.h, aw6Var.h)) {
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
