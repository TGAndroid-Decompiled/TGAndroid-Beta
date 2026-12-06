package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class lx6 {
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
    public final ct5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final ys5 g;
    public final byte[] h;

    static {
        String str = dkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public lx6(kx6 kx6Var) {
        boolean z;
        byte[] bArr;
        if (kx6Var.f && kx6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        u4f.p(z);
        UUID uuid = kx6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = kx6Var.b;
        this.c = kx6Var.c;
        this.d = kx6Var.d;
        this.f = kx6Var.f;
        this.e = kx6Var.e;
        this.g = kx6Var.g;
        byte[] bArr2 = kx6Var.h;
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
        if (!(obj instanceof lx6)) {
            return false;
        }
        lx6 lx6Var = (lx6) obj;
        if (this.a.equals(lx6Var.a) && Objects.equals(this.b, lx6Var.b) && Objects.equals(this.c, lx6Var.c) && this.d == lx6Var.d && this.f == lx6Var.f && this.e == lx6Var.e && this.g.equals(lx6Var.g) && Arrays.equals(this.h, lx6Var.h)) {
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
