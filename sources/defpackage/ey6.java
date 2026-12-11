package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class ey6 {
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
    public final fu5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final bu5 g;
    public final byte[] h;

    static {
        String str = nkc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ey6(dy6 dy6Var) {
        boolean z;
        byte[] bArr;
        if (dy6Var.f && dy6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        g5f.p(z);
        UUID uuid = dy6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = dy6Var.b;
        this.c = dy6Var.c;
        this.d = dy6Var.d;
        this.f = dy6Var.f;
        this.e = dy6Var.e;
        this.g = dy6Var.g;
        byte[] bArr2 = dy6Var.h;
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
        if (!(obj instanceof ey6)) {
            return false;
        }
        ey6 ey6Var = (ey6) obj;
        if (this.a.equals(ey6Var.a) && Objects.equals(this.b, ey6Var.b) && Objects.equals(this.c, ey6Var.c) && this.d == ey6Var.d && this.f == ey6Var.f && this.e == ey6Var.e && this.g.equals(ey6Var.g) && Arrays.equals(this.h, ey6Var.h)) {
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
