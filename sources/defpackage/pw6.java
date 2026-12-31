package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class pw6 {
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
    public final zr5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final vr5 g;
    public final byte[] h;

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

    public pw6(ow6 ow6Var) {
        boolean z;
        byte[] bArr;
        if (ow6Var.f && ow6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        a7i.q(z);
        UUID uuid = ow6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = ow6Var.b;
        this.c = ow6Var.c;
        this.d = ow6Var.d;
        this.f = ow6Var.f;
        this.e = ow6Var.e;
        this.g = ow6Var.g;
        byte[] bArr2 = ow6Var.h;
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
        if (!(obj instanceof pw6)) {
            return false;
        }
        pw6 pw6Var = (pw6) obj;
        if (this.a.equals(pw6Var.a) && Objects.equals(this.b, pw6Var.b) && Objects.equals(this.c, pw6Var.c) && this.d == pw6Var.d && this.f == pw6Var.f && this.e == pw6Var.e && this.g.equals(pw6Var.g) && Arrays.equals(this.h, pw6Var.h)) {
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
