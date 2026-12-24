package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class k67 {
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
    public final f16 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final b16 g;
    public final byte[] h;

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

    public k67(j67 j67Var) {
        boolean z;
        byte[] bArr;
        if (j67Var.f && j67Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        alf.q(z);
        UUID uuid = j67Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = j67Var.b;
        this.c = j67Var.c;
        this.d = j67Var.d;
        this.f = j67Var.f;
        this.e = j67Var.e;
        this.g = j67Var.g;
        byte[] bArr2 = j67Var.h;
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
        if (!(obj instanceof k67)) {
            return false;
        }
        k67 k67Var = (k67) obj;
        if (this.a.equals(k67Var.a) && Objects.equals(this.b, k67Var.b) && Objects.equals(this.c, k67Var.c) && this.d == k67Var.d && this.f == k67Var.f && this.e == k67Var.e && this.g.equals(k67Var.g) && Arrays.equals(this.h, k67Var.h)) {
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
