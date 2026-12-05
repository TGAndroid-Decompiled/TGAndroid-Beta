package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class fx6 {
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
    public final vs5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final rs5 g;
    public final byte[] h;

    static {
        String str = wjc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public fx6(ex6 ex6Var) {
        boolean z;
        byte[] bArr;
        if (ex6Var.f && ex6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        q4f.p(z);
        UUID uuid = ex6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = ex6Var.b;
        this.c = ex6Var.c;
        this.d = ex6Var.d;
        this.f = ex6Var.f;
        this.e = ex6Var.e;
        this.g = ex6Var.g;
        byte[] bArr2 = ex6Var.h;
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
        if (!(obj instanceof fx6)) {
            return false;
        }
        fx6 fx6Var = (fx6) obj;
        if (this.a.equals(fx6Var.a) && Objects.equals(this.b, fx6Var.b) && Objects.equals(this.c, fx6Var.c) && this.d == fx6Var.d && this.f == fx6Var.f && this.e == fx6Var.e && this.g.equals(fx6Var.g) && Arrays.equals(this.h, fx6Var.h)) {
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
