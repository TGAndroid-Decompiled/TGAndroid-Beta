package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class tw6 {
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
    public final ms5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final is5 g;
    public final byte[] h;

    static {
        String str = gic.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public tw6(sw6 sw6Var) {
        boolean z;
        byte[] bArr;
        if (sw6Var.f && sw6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        UUID uuid = sw6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = sw6Var.b;
        this.c = sw6Var.c;
        this.d = sw6Var.d;
        this.f = sw6Var.f;
        this.e = sw6Var.e;
        this.g = sw6Var.g;
        byte[] bArr2 = sw6Var.h;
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
        if (!(obj instanceof tw6)) {
            return false;
        }
        tw6 tw6Var = (tw6) obj;
        if (this.a.equals(tw6Var.a) && Objects.equals(this.b, tw6Var.b) && Objects.equals(this.c, tw6Var.c) && this.d == tw6Var.d && this.f == tw6Var.f && this.e == tw6Var.e && this.g.equals(tw6Var.g) && Arrays.equals(this.h, tw6Var.h)) {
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
