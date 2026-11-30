package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class bu6 {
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
    public final sp5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final op5 g;
    public final byte[] h;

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

    public bu6(au6 au6Var) {
        boolean z;
        byte[] bArr;
        if (au6Var.f && au6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        yye.p(z);
        UUID uuid = au6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = au6Var.b;
        this.c = au6Var.c;
        this.d = au6Var.d;
        this.f = au6Var.f;
        this.e = au6Var.e;
        this.g = au6Var.g;
        byte[] bArr2 = au6Var.h;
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
        if (!(obj instanceof bu6)) {
            return false;
        }
        bu6 bu6Var = (bu6) obj;
        if (this.a.equals(bu6Var.a) && Objects.equals(this.b, bu6Var.b) && Objects.equals(this.c, bu6Var.c) && this.d == bu6Var.d && this.f == bu6Var.f && this.e == bu6Var.e && this.g.equals(bu6Var.g) && Arrays.equals(this.h, bu6Var.h)) {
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
